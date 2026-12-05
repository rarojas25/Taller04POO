package spootify.logica;

import spootify.dominio.Audio;

public interface OyenteReproductor {

	void audioCambio(Audio audio);
	void errorReproduccion(String mensaje);
}
