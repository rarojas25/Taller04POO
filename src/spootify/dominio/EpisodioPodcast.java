package spootify.dominio;

import spootify.visitor.*;

public class EpisodioPodcast extends Audio {
	private String nombrePodcast;
	private int numeroEpisodio;
	private Podcast podcast;
	
	public EpisodioPodcast(String titulo, String nombrePodcast, int numeroEpisodio
			, String rutaSonido, String rutaPortada) {
		super(titulo, rutaSonido, rutaPortada);
		this.nombrePodcast = nombrePodcast;
		this.numeroEpisodio = numeroEpisodio;
		this.podcast = null;
	}

	public String getNombrePodcast() {
		return nombrePodcast;
	}

	public int getNumeroEpisodio() {
		return numeroEpisodio;
	}
	
	public Podcast getPodcast() {
		return podcast;
	}

	public void setPodcast(Podcast podcast) {
		this.podcast = podcast;
	}
	
	@Override
	public String getSubtitulo() {
		return nombrePodcast;
	}
	
	@Override
	public String getDescripcion() {
		return "[Podcast] " + nombrePodcast + " - EP. " + numeroEpisodio + ": " + getTitulo();
	}
	
	@Override
	public void aceptar(VisitanteAudio visitante) {
		visitante.visitar(this);
	}
	
}
