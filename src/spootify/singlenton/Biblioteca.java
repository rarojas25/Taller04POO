package spootify.singlenton;

import java.util.ArrayList;
import java.util.HashMap;

import spootify.dominio.Audio;
import spootify.dominio.Cancion;
import spootify.dominio.EpisodioPodcast;
import spootify.dominio.Playlist;
import spootify.dominio.Podcast;

public class Biblioteca {
	
	private static Biblioteca instancia;
	
	private ArrayList<Audio> audios;
	private HashMap<String, Podcast> podcasts;
	private ArrayList<Playlist> playlists;
	private ArrayList<String> errores;
	
	private Biblioteca() {
		audios = new ArrayList<Audio>();
		podcasts = new HashMap<String, Podcast>();
		playlists = new ArrayList<Playlist>();
		errores = new ArrayList<String>();
	}
	
	public static Biblioteca getInstacia() {
		if(instancia == null) {
			instancia = new Biblioteca();
		}
		return instancia;
	}
	
	public void cargarDesdearchivo(String ruta) {
		audios.clear();
		podcasts.clear();
		errores.clear();
		audios.addAll(LectorBiblioteca.leer(ruta, errores));
		
		for(int i = 0; i < audios.size(); i++) {
			Audio audio = audios.get(i);
			if(audio instanceof EpisodioPodcast) {
				agruparEpisodio((EpisodioPodcast) audio);
			}
		}
	}
	
	private void agruparEpisodio(EpisodioPodcast episodio) {
		Podcast podcast = podcasts.get(episodio.getNombrePodcast());
		if(podcast == null) {
			podcast = new Podcast(episodio.getNombrePodcast());
			podcasts.put(episodio.getNombrePodcast(), podcast);
		}
		podcast.agregarEpisodio(episodio);
	}
	
	public ArrayList<Audio> getAudios(){
		return new ArrayList<Audio>(audios);
	}
	
	public ArrayList<Cancion> getCanciones(){
		ArrayList<Cancion> canciones = new ArrayList<Cancion>();
		for(int i = 0; i < audios.size(); i++) {
			if(audios.get(i) instanceof Cancion) {
				canciones.add((Cancion) audios.get(i));
			}
		}
		return canciones;
	}
	
	public ArrayList<Audio> buscar(String texto){
		String buscado = texto.trim();
		if(buscado.isEmpty()) {
			return getAudios();
		}
		ArrayList<Audio> resultado = new ArrayList<Audio>();
		for(int i = 0; i < audios.size(); i++) {
			if(audios.get(i).coincideConBusqueda(buscado)) {
				resultado.add(audios.get(i));
			}
		}
		return resultado;
	}
	
	public ArrayList<String> getErrores(){
		return new ArrayList<String>(errores);
	}
	
	public ArrayList<Playlist> getPlaylists(){
		return new ArrayList<Playlist>(playlists);
	}

	public Playlist crearPlaylist(String nombre) {
		String nombreLimpio = nombre.trim();
		for(int i = 0; i < playlists.size(); i++){
			if(nombreLimpio.isEmpty()) {
				throw new IllegalArgumentException("Ya hiciste una playlist con ese nombre");
			}
		}
		Playlist playlist = new Playlist(nombreLimpio);
		playlists.add(playlist);
		return playlist;

		}	
	}