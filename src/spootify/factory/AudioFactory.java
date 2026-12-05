package spootify.factory;

import spootify.dominio.*;

public class AudioFactory {

	public static Audio crearAudio(String[] partes) {
		if(partes.length == 0 || partes[0].isEmpty()) {
			throw new IllegalArgumentException("La linea esta vacia");
		}
		String tipo = partes[0].toLowerCase();
		if(tipo.equals("cancion")) {
			if(partes.length != 6) {
				throw new IllegalArgumentException("Una cancion necesita 6 campos y tiene " + partes.length);
			}
			return new Cancion(partes[1], partes[2], partes[2], partes[3], partes[4], partes[5]);
		}
		if(tipo.equals("podcast")) {
			if(partes.length != 6) {
				throw new IllegalArgumentException("Una cancion necesita 6 campos y tiene " + partes.length);
			}
			try {
				int numero = Integer.parseInt(partes[3]);
				return new EpisodioPodcast(partes[1], partes[2], numero, partes[4], partes[5]);
			}catch(NumberFormatException e) {
				throw new IllegalArgumentException("Este numero de episodios no es valido:  " + partes[3]);
			}
		}
		throw new IllegalArgumentException("Tipo de audio desconocido: " + partes[0]);

	}
}
