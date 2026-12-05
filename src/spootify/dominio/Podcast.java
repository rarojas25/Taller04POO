package spootify.dominio;

import java.util.ArrayList;

public class Podcast {
	private String nombre;
	private ArrayList<EpisodioPodcast> episodios;
	
	public Podcast(String nombre) {
		super();
		this.nombre = nombre;
		this.episodios = new ArrayList<EpisodioPodcast>();
	}

	public String getNombre() {
		return nombre;
	}

	public int getCantidadEpisodios() {
		return episodios.size();
	}
	
	public void agregarEpisodio(EpisodioPodcast episodio) {
		int posicion = 0;
		while(posicion < episodios.size() && episodios.get(posicion).getNumeroEpisodio() <= episodio.getNumeroEpisodio()) {
			posicion++;
		}
		episodios.add(posicion, episodio);
		episodio.setPodcast(this);
	}
	
	public EpisodioPodcast getSiguiente(EpisodioPodcast actual) {
		int indice = episodios.indexOf(actual);
		if(indice == -1) {
			return actual;
		}
		return episodios.get((indice + 1) % episodios.size());
	}
	
	public EpisodioPodcast getAnterior(EpisodioPodcast actual) {
		int indice = episodios.indexOf(actual);
		if(indice == -1) {
			return actual;
		}
		return episodios.get((indice - 1 + episodios.size()) % episodios.size());
	}
}
