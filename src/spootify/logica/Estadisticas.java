package spootify.logica;

import java.util.ArrayList;
import spootify.dominio.Audio;
import spootify.visitor.ContadorVisitante;

public class Estadisticas {
	private ArrayList<Audio> historial;
	private ArrayList<Audio> saltados;
	private Long microsegundosEscuchados;
	
	public Estadisticas(){
		historial = new ArrayList<Audio>();
		saltados = new ArrayList<Audio>();
		microsegundosEscuchados = 0;
	}
	
	public void registrarReproduccion(Audio audio) {
		historial.add(audio);
	}
	
	public void registrarSalto(Audio audio) {
		saltados.add(audio);
	}
	
	public void sumarMicrosegundos(Long microsegundos) {
		microsegundosEscuchados += microsegundos;
	}
	
	public Long gerMicrosegundosEscuchados() {
		return microsegundosEscuchados;
	}
	
	private ContadorVisitante contar(ArrayList<Audio> lista) {
		ContadorVisitante contador = new ContadorVisitante();
		for(int i = 0; i < lista.size(); i++) {
			lista.get(i).aceptar(contador);;
		}
		return contador;
	}
	
	public String getCancionesMasEscuchadas() {
		return contar(historial).getCancionMasVista();
	}
	
	public String getCancionMasSaltada() {
		return contar(saltados).getCancionMasVista();
	}
	
	public String getArtistaMasEscuchado() {
		return contar(historial).getArtistaMasVisto();
	}
	
	public String getPodcastMasEscuchado() {
		return contar(historial).getPodcastMasVisto();
	}
	
}
