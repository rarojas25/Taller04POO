package spootify.dominio;

import spootify.visitor.*;

public class Cancion extends Audio {
	private String artista;
	private String genero;
	
	public Cancion(String titulo, String artista, String genero, String rutaSonido, String rutaPortada) {
		super(titulo, rutaSonido, rutaPortada);
		this.artista = artista;
		this.genero = genero;
	}

	public String getArtista() {
		return artista;
	}

	public String getGenero() {
		return genero;
	}
	
	@Override
	public String getSubtitulo() {
		return artista;
	}
	
	@Override
	public String getDescripcion() {
		return getTitulo() + " - " + artista + " [" + genero + "]";
	}
	
	@Override
	public void aceptar(VisitanteAudio visitante) {
		visitante.visitar(this);
	}
	
	@Override
	public boolean coincideConBusqueda(String texto) {
		return super.coincideConBusqueda(texto) || genero.toLowerCase().contains(texto.toLowerCase());
	}
	
}
