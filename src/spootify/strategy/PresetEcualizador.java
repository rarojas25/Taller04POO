package spootify.strategy;

import javax.sound.sampled.AudioFormat;

public interface PresetEcualizador {
	
	String getNombre();
	double[] getBandas();
	byte[] procesar(byte[] datos, AudioFormat formato);
}
