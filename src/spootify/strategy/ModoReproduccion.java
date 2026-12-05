package spootify.strategy;

import java.util.ArrayList;
import spootify.dominio.Cancion;

public interface ModoReproduccion {
	
	String getNombre();
	ArrayList<Cancion> ordenar(ArrayList<Cancion> restantes, ArrayList<Cancion> ordenPlaylist);
}
