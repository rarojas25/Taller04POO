package spootify.visitor;

import spootify.dominio.*;

public interface VisitanteAudio {
	
	void visitar(Cancion cancion);
	void visitar(EpisodioPodcast episodio);
}
