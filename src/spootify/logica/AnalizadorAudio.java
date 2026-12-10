package spootify.logica;

import javax.sound.sampled.AudioFormat;

public class AnalizadorAudio {
	public static final double DB_MINIMO = -60.0;
	private static final double VENTANA_SEG = 0.03;
	
	public static double calcularDecibeles(byte[] datos, AudioFormat formato, int frameActual) {
		int tamFrame = formato.getFrameSize();
		if(tamFrame <= 0 || frameActual < 0) {
			return DB_MINIMO;
		}
		int inicio = frameActual * tamFrame;
		int framesVentana = (int) (formato.getSampleRate() * VENTANA_SEG);
		int fin = Math.min(datos.length, inicio + framesVentana * tamFrame);
	
		double sumaCuadrados = 0;
		int cantidad = 0;
		for(int i = inicio; i + 1 < fin; i += 2) {
			short muestra = (short)((datos[i + 1] << 8) | (datos[i] & 0xFF));
			sumaCuadrados += muestra * muestra;
			cantidad++;
		}
		if(cantidad == 0) {
			return DB_MINIMO;
		}
		
		double rms = Math.sqrt(sumaCuadrados / cantidad);
		double decibeles = 20 * Math.log10(rms / 32768.0);
		if(decibeles < DB_MINIMO) {
			return DB_MINIMO;
		}
		return decibeles;
	}
	
}
