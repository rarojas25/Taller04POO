package spootify.strategy;

import java.util.ArrayList;
import java.util.Collections;
import spootify.dominio.Cancion;

public class ModoAleatorio  implements ModoReproduccion{

	@Override
	public String getNombre() {
		return "Aleatorio";
	}
	
	@Override
	public ArrayList<Cancion> ordenar(ArrayList<Cancion> restantes, ArrayList<Cancion> ordenPlaylist){
		ArrayList<Cancion> resultado = new ArrayList<Cancion>(restantes);
		Collections.shuffle(resultado);//
		return resultado;
	}
}
