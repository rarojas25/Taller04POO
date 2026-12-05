package spootify.visitor;

import java.util.ArrayList;
import java.util.LinkedHashMap;

import spootify.dominio.Cancion;
import spootify.dominio.EpisodioPodcast;

public class ContadorVisitante implements VisitanteAudio {
	
	private LinkedHashMap<String, Integer> conteoCanciones;
	private LinkedHashMap<String, Integer> conteoArtistas;
	private LinkedHashMap<String, Integer> conteoPodcasts;
	
	
	public ContadorVisitante() {
		conteoCanciones = new LinkedHashMap<String, Integer>();
		conteoArtistas = new LinkedHashMap<String, Integer>();
		conteoPodcasts = new LinkedHashMap<String, Integer>();
	}
	
	@Override
	public void visitar(Cancion cancion) {
		sumar(conteoCanciones, cancion.getTitulo() + " - " + cancion.getArtista());
		sumar(conteoArtistas, cancion.getArtista());
	}
	
	@Override
	public void visitar(EpisodioPodcast episodio) {
		sumar(conteoPodcasts, episodio.getNombrePodcast());
	}
	
	private void sumar(LinkedHashMap<String, Integer> conteo, String clave) {
		Integer actual = conteo.get(clave);
		if(actual == null) {
			conteo.put(clave, 1);
		}else {
			conteo.put(clave, actual + 1);
		}
	}
	
	private String buscarMayor(LinkedHashMap<String, Integer> conteo) {
		String mejor = null;
		int mejorCantidad = 0;
		ArrayList<String> claves = new ArrayList<String>(conteo.keySet());
		for(int i = 0; i < claves.size(); i++) {
			int cantidad = conteo.get(claves.get(i));
			if(cantidad > mejorCantidad) {
				mejor = claves.get(i);
				mejorCantidad = cantidad;
			}
		}
		return mejor;
	}
	
	private String armarTexto(LinkedHashMap<String, Integer> conteo) {
		String mayor = buscarMayor(conteo);
		if(mayor == null) {
			return "Sin datos";
		}
		int veces = conteo.get(mayor);
		if(veces == 1) {
			return mayor + " (1 vez)";
		}
		return mayor + " (" + veces + " veces)";
	}
	
	public String getCancionMasVista() {
		return armarTexto(conteoCanciones);
	}
	
	public String getArtistaMasVisto() {
		return armarTexto(conteoArtistas);
	}
	
	public String getPodcastMasVisto() {
		return armarTexto(conteoPodcasts);
	}

}
