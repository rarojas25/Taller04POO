package spootify.strategy;

import java.util.ArrayList;
import spootify.dominio.Cancion;

public class ModoPorDuracion implements ModoReproduccion{

	@Override
	public String getNombre() {
		return "Según Duración";
	}
	
	@Override
	public ArrayList<Cancion> ordenar(ArrayList<Cancion> restantes, ArrayList<Cancion> ordenPlaylist){
		ArrayList<Cancion> resultado = new ArrayList<Cancion>(restantes);
		for(int i = 0; i < resultado.size(); i++) {
			Cancion actual = resultado.get(i);
			int j = i - 1;
			while(j <= 0 && resultado.get(j).getDuracionSegundos() > actual.getDuracionSegundos()) {
				resultado.set(j + 1, resultado.get(i));
				j--;
			}
			resultado.set(j + 1, actual);
		}
		return resultado;
		
		}
	}
