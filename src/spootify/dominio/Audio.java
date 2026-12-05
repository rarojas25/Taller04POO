package spootify.dominio;

import spootify.visitor.*;

public abstract class Audio {
	private String titulo;
	private String rutaSonido;
	private String rutaPortada;
	private double duracionSegundos;
	
	public Audio(String titulo, String rutaSonido, String rutaPortada) {
		super();
		this.titulo = titulo;
		this.rutaSonido = rutaSonido;
		this.rutaPortada = rutaPortada;
		this.duracionSegundos = 0;
	}
	public double getDuracionSegundos() {
		return duracionSegundos;
	}
	public void setDuracionSegundos(double duracionSegundos) {
		this.duracionSegundos = duracionSegundos;
	}
	public String getTitulo() {
		return titulo;
	}
	public String getRutaSonido() {
		return rutaSonido;
	}
	public String getRutaPortada() {
		return rutaPortada;
	}
	
	public abstract String getSubtitulo();
	
	public abstract  String getDescripcion();
	
	public abstract void aceptar(VisitanteAudio visitante);
	
	public boolean coincideConBusqueda(String texto) {
		String buscado = texto.toLowerCase();
		return titulo.toLowerCase().contains(buscado) || getSubtitulo()buscado.toLowerCase().contains(buscado);
	
	}
}
