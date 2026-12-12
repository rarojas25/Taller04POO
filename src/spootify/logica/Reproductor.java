package spootify.logica;

import java.io.*;
import java.util.ArrayList;
import javax.sound.sampled.*;
import spootify.dominio.*;
import spootify.strategy.*;

public class Reproductor {
	
	private static final int REVISIONES_PARA_TERMINAR = 3;
	private Clip clip;
	private AudioFormat formato;
	private byte[] datosOriginales;
	private byte[] datosProcesados;
	private Audio audioActual;
	private boolean pausado;
	private int revisionesDetenido;
	
	private PresetEcualizador preset;
	private ModoReproduccion modo;
	private ArrayList<Audio> cola;
	private int indiceActual;
	private Playlist playlistActual;
	
	private Estadisticas estadisticas;
	private OyenteReproductor oyente;
	
	public Reproductor() {
		preset = CatalogoPresets.crearPresetInicial();
		modo = new ModoNormal();
		cola = new ArrayList<Audio>();
		indiceActual = -1;
		estadisticas = new Estadisticas();
	}
	
	public void setOyente(OyenteReproductor oyente) {
		this.oyente = oyente;
	}
	
	public Audio getAudioActual() {
		return audioActual;
	}
	
	public boolean isPausado() {
		return pausado;
	}
	
	public Estadisticas getEstadisticas() {
		return estadisticas;
	}
	
	public PresetEcualizador getPresetActual() {
		return preset;
	}
	
	public long getMicrosegundosActuales() {
		if(clip == null) {
			return 0;
		}
		return clip.getMicrosecondPosition();
	}
	
	public long getMicrosegundosTotales() {
		if(clip == null) {
			return 0;
		}
		return clip.getMicrosecondLength();
	}
	
	public double getDecibelesActuales() {
		if(clip == null) {
			return AnalizadorAudio.DB_MINIMO;
		}
		byte[] muestraDatos = (datosProcesados != null) ? datosProcesados : datosOriginales;
		if(muestraDatos == null || formato == null) {
			return AnalizadorAudio.DB_MINIMO;
		}
		return AnalizadorAudio.calcularDecibeles(muestraDatos, formato, clip.getFramePosition());
	}
	
	public double getMinutosEscuchados() {
		double microsegundos = estadisticas.getMicrosegundosEscuchados();
		if(clip != null) {
			microsegundos += clip.getMicrosecondPosition();
		}
		
		return microsegundos / 60000000.0;
	}
	
	public void reproducirAudio(Audio audio) {
		
		detenerActual(false);
		playlistActual = null;
		cola = new ArrayList<Audio>();
		cola.add(audio);
		indiceActual = 0;
		String error = cargarYEmpezar(audio);
		if(error != null) {
			avisarCambio(null);
			avisarError(error);
		}
	}
	
	public void reproducirPlaylist(Playlist playlist) {
		if(playlist.estaVacia()) {
			avisarError("La playlist \"" + playlist.getNombre() + "\" no tiene canciones.");
			return;
		}
		detenerActual(false);//terminarSolo:false;
		playlistActual = playlist;
		ArrayList<Cancion> ordenadas = modo.ordenar(playlist.getCanciones(), playlist.getCanciones());
		cola = new ArrayList<Audio>(ordenadas);
		indiceActual = -1;
		cambiarAudio(true, false);	
	}
	
	public void alternarPausa() {
		if(clip == null) {
			return;
		}
		if(pausado) {
			pausado = false;
			revisionesDetenido = 0;
			clip.start();
		}else {
			pausado = true;
			clip.stop();
		}
	}

	public void siguiente() {
		if(audioActual == null) {
			return;
		}
		estadisticas.registrarSalto(audioActual);
		cambiarAudio(true, false);
	}
	
	public void anterior() {
		if(audioActual == null) {
			return;
		}
		estadisticas.registrarSalto(audioActual);
		cambiarAudio(false, false);
	}
	
	public void setModo(ModoReproduccion nuevoModo) {
		modo = nuevoModo;
		if(playlistActual == null || indiceActual < 0) {
			return;
		}
		ArrayList<Cancion> restantes = new ArrayList<Cancion>();
		for(int i = indiceActual + 1; i < cola.size(); i++) {
			Audio elemento = cola.get(i);
			if(elemento instanceof Cancion) {
				restantes.add((Cancion) elemento);
			}
		}
		ArrayList<Cancion> reordenadas = modo.ordenar(restantes, playlistActual.getCanciones());
		ArrayList<Audio> nuevaCola = new ArrayList<Audio>();
		for(int i = 0; i <= indiceActual; i++) {
			nuevaCola.add(cola.get(i));
		}
		nuevaCola.addAll(reordenadas);
		cola = nuevaCola;
	}
	
	public void setPreset(PresetEcualizador nuevoPreset) {
		preset = nuevoPreset;
		if(clip == null || datosOriginales == null) {
			return;
		}
		long posicion = clip.getMicrosecondPosition();
		boolean estabaPausado = pausado;
		clip.stop();
		clip.close();
		datosProcesados = preset.procesar(datosOriginales, formato);
		try {
			Clip nuevoClip = AudioSystem.getClip();
			nuevoClip.open(formato, datosProcesados, 0, datosProcesados.length);
			nuevoClip.setMicrosecondPosition(posicion);
			clip = nuevoClip;
			revisionesDetenido = 0;
			if(!estabaPausado) {
				clip.start();
			}
		}catch(LineUnavailableException e) {
			fallarAlCambiarPreset();
		}catch(RuntimeException e) {
			fallarAlCambiarPreset();
		}
	}
	
	private void fallarAlCambiarPreset() {
		clip = null;
		audioActual = null;
		datosOriginales = null;
		datosProcesados = null;
		pausado = false;
		avisarCambio(null);
		avisarError("No se pudo aplicar el preset al audio");
	}
	
	public void actualizar() {
		if(clip == null || pausado) {
			return;
		}
		if(clip.isRunning()) {
			revisionesDetenido = 0;
			return;
		}
		revisionesDetenido++;
		if(revisionesDetenido >= REVISIONES_PARA_TERMINAR) {
			cambiarAudio(true, true);
		}
	}
	
	private void detenerActual(boolean terminoSolo) {
		if(clip == null) {
			return;
		}
		if(terminoSolo) {
			estadisticas.sumarMicrosegundos(clip.getMicrosecondLength());
		}else {
			estadisticas.sumarMicrosegundos(clip.getMicrosecondPosition());
		}
		clip.stop();
		clip.close();
		clip = null;
		audioActual = null;
		datosOriginales = null;
		datosProcesados = null;
		pausado = false;
	}
	
	private void cambiarAudio(boolean haciaAdelante, boolean terminarSolo) {
	
		Audio referencia = audioActual;
		detenerActual(terminarSolo);
		int maxIntentos = cantidadDelGrupo(referencia);
		String errores = "";
		boolean iniciado = false;
		int intento = 0;
		
		while(intento < maxIntentos && !iniciado) {
			
			Audio destino;
			if(haciaAdelante) {
				destino = calcularSiguiente(referencia);
			}else {
				destino = calcularAnterior(referencia);
			}
			if(destino == null) {
				break;
			}
			String error = cargarYEmpezar(destino);
			if(error == null) {
				iniciado = true;
			}else {
				errores += error + "\n";
				if(destino == referencia) {
					break;
				}
				referencia = destino;
			}
			intento++;
		}
		if(!iniciado) {
			avisarCambio(null);
		}
		if(!errores.isEmpty()) {
			avisarError(errores.trim());
		}
	}
	
	private int cantidadDelGrupo(Audio referencia) {
		if(referencia instanceof EpisodioPodcast) {
			Podcast podcast = ((EpisodioPodcast) referencia).getPodcast();
			if(podcast != null) {
				return podcast.getCantidadEpisodios();
			}
		}
		return Math.max(cola.size(), 1);
	}
	
	private Audio calcularSiguiente(Audio referencia) {
		if(referencia instanceof EpisodioPodcast) {
			EpisodioPodcast episodio = (EpisodioPodcast) referencia;
			if(episodio.getPodcast() == null) {
				return null;
			}
			return episodio.getPodcast().getSiguiente(episodio);
		}
		if(indiceActual + 1 < cola.size()) {
			indiceActual++;
			return cola.get(indiceActual);
		}
		return null;
	}
	
	private Audio calcularAnterior(Audio referencia) {
		if(referencia instanceof EpisodioPodcast) {
			EpisodioPodcast episodio = (EpisodioPodcast) referencia;
			if(episodio.getPodcast() == null) {
				return null;
			}
			return episodio.getPodcast().getAnterior(episodio);
		}
		if(indiceActual > 0) {
			indiceActual--;
		}
		if(indiceActual >= 0 && indiceActual < cola.size()) {
			return cola.get(indiceActual);
		}
		return null;
	}
	
	private boolean esEcualizable(AudioFormat formatoLeido) {
		return formatoLeido.getEncoding() == AudioFormat.Encoding.PCM_SIGNED
				&& formatoLeido.getSampleSizeInBits() == 16 
				&& !formatoLeido.isBigEndian();
	}
	
	private String cargarYEmpezar(Audio audio) {
		File archivo = new File(audio.getRutaSonido());
		if(!archivo.isFile()) {
			return "No se encontro el archivo  de sonido: " + audio.getRutaSonido();
		}
		AudioInputStream flujo = null;
		try {
			flujo = AudioSystem.getAudioInputStream(archivo);
			AudioFormat formatoLeido = flujo.getFormat();
			Clip nuevoClip = AudioSystem.getClip();
			byte[] originales = null;
			byte[] procesados = null;
			if(esEcualizable(formatoLeido)) {
				originales = flujo.readAllBytes();
				procesados = preset.procesar(originales, formatoLeido);
				nuevoClip.open(formatoLeido, procesados, 0, procesados.length);
			}else {
				nuevoClip.open(flujo);
			}
			formato = formatoLeido;
			datosOriginales = originales;
			datosProcesados = procesados;
			clip = nuevoClip;
			
		}catch(UnsupportedAudioFileException e) {
			return "Formato de audio no soportado: " + audio.getRutaSonido();
 		}catch(IOException e) {
 			return "No se pudo leer el archivo: " + audio.getRutaSonido();
 		}catch(LineUnavailableException e) {
 			return "No hay una salida de audio disponible";
 		}catch(RuntimeException e) {
 			return "No se pudo reproducir: " + audio.getRutaSonido();
 		}finally {
 			if(flujo != null) {
 				try {
 					flujo.close();
 				}catch(IOException e) {
 					System.out.println("No se pudo cerrar el archivo de audio");
 				}
 			}
 		}
		
		if(audio.getDuracionSegundos() <= 0) {
			audio.setDuracionSegundos(clip.getMicrosecondLength() / 1000000.0);
		}
		
		audioActual = audio;
		pausado = false;
		revisionesDetenido = 0;
		clip.start();
		estadisticas.registrarReproduccion(audio);
		avisarCambio(audio);
		return null;
	}
	
	private void avisarCambio(Audio audio) {
		if(oyente != null) {
			oyente.audioCambiado(audio);
		}
	}
	
	private void avisarError(String mensaje) {
		if(oyente != null) {
			oyente.errorReproduccion(mensaje);
		}
	}
}