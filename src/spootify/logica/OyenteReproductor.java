package spootify.logica;

import spootify.dominio.Audio;

public interface OyenteReproductor {

	void audioCambiado(Audio audio);
	void errorReproduccion(String mensaje);
}
