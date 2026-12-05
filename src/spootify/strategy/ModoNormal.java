package spootify.strategy;

import java.util.ArrayList;
import spootify.dominio.Cancion;

public class ModoNormal implements ModoReproduccion {
	
	@Override
	public String getNombre() {
		return "Normal";
	}
	
	@Override
	public ArrayList<Cancion> ordenar(ArrayList<Cancion> restantes, ArrayList<Cancion> ordenPlaylist){
		ArrayList<Cancion> resultado = new ArrayList<Cancion>();
		for(int i = 0; i < ordenPlaylist.size(); i++) {
			if(restantes.contains(ordenPlaylist.get(i))) {
				resultado.add(ordenPlaylist.get(i));
			}	
		}
		return resultado;
	}
}
