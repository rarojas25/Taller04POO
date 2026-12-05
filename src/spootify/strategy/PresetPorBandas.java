package spootify.strategy;

import javax.sound.sampled.AudioFormat;

public class PresetPorBandas implements PresetEcualizador {

	private String nombre;
	private double multiplicadorGraves;
	private double multiplicadorMedios;
	private double multiplicadorAgudos;
	
	public PresetPorBandas(String nombre, double graves, double medios,
			double agudos) {
		super();
		this.nombre = nombre;
		this.multiplicadorGraves = graves;
		this.multiplicadorMedios = medios;
		this.multiplicadorAgudos = agudos;
	}
	
	@Override
	public String getNombre() {
		return nombre;
	}
	
	@Override
	public double[] getBandas() {
		return new double[] { multiplicadorGraves, multiplicadorMedios, multiplicadorAgudos };
	}

	@Override
	public byte[] procesar(byte[] datos, AudioFormat formato) {
		int canales = formato.getChannels();
		double frecuencia = formato.getSampleRate();
		double kFuerte = 1 - Math.exp(-2 * Math.PI * 250 / frecuencia);
		double kLeve = 1 - Math.exp(-2 * Math.PI * 4000 / frecuencia);

		double[] suaveFuerte = new double[canales];
		double[] suaveLeve = new double[canales];
		
		byte[] resultado = datos.clone();
		int canal = 0;
		for(int i = 0; i + 1 < datos.length; i += 2) {
			short muestra = (short)((datos[i + 1] << 8) | (datos[i] & 0xFF));
			double x = muestra;
			
			suaveFuerte[canal] += kFuerte * (x - suaveFuerte[canal]);
			suaveFuerte[canal] += kLeve * (x - suaveLeve[canal]);
			double graves = suaveFuerte[canal];
			double agudos = x - suaveLeve[canal];
			double medios = x- graves -  agudos;
			double y = graves * multiplicadorGraves + medios * multiplicadorMedios + agudos * multiplicadorAgudos; 
		
			long valor = Math.round(y);
			if(valor > 32767) {
				valor = 32767;
			}
			if(valor < -32768) {
			valor = -32768;
			}
			resultado[i] = (byte) (valor & 0xFF);
			resultado[i + 1] = (byte) ((valor >> 8 ) & 0xFF);
			
			canal = (canal + 1) % canales;
		}
		return resultado;
	}

}
