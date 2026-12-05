package spootify.dominio;

import java.util.ArrayList;

public class Playlist {
	private String nombre;
	private ArrayList<Cancion> canciones;
	
	public Playlist(String nombre) {
		super();
		this.nombre = nombre;
		this.canciones = new ArrayList<Cancion>();
	}

	public String getNombre() {
		return nombre;
	}

	public ArrayList<Cancion> getCanciones() {
		return new ArrayList<Cancion>(canciones);
	}
	
	public int getCantidad() {
		return canciones.size();
	}
	
	public boolean estaVacia() {
		return canciones.isEmpty();
	}
	
	public boolean agregarCancion(Cancion cancion) {
		if(canciones.contains(cancion)) {
			return false;
		}
		canciones.add(cancion);
		return true;
	}
	
	public void quitarCancion(Cancion cancion) {
		canciones.remove(cancion);
	}
	
	@Override
	public String toString() {
		return nombre + " (" + canciones.size() + ")";
	}
	
	
	
	
}
