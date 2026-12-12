package spootify.logica;

import java.io.*;
import java.util.ArrayList;
import javax.sound.sampled.*;
import spootify.dominio.Audio;
import spootify.factory.AudioFactory;

public class LectorBiblioteca {
	
	public static ArrayList<Audio> leer(String ruta, ArrayList<String> errores){
		ArrayList<Audio> audios = new ArrayList<Audio>();
		File archivo = new File(ruta);
		if(!archivo.isFile()) {
			errores.add("No se encontro el archivo de biblioteca: " + ruta);
			return audios;
		}
		BufferedReader lector = null;
		try {
			lector = new BufferedReader(new InputStreamReader(new FileInputStream(archivo), "UTF-8"));
			String linea = lector.readLine();
			int numeroLinea = 1;
			while(linea != null) {
				if(numeroLinea == 1 && linea.startsWith("\uFEFF")) {
					linea = linea.substring(1);
				}
				linea = linea.trim();
				if(!linea.isEmpty()) {
					procesarLinea(linea, numeroLinea, audios, errores);
				}
				linea = lector.readLine();
				numeroLinea++;
			}
		}catch(IOException e) {
			errores.add("Errores al leer " + ruta + ": " + e.getMessage());
		}finally{
			if(lector != null) {
				try {
					lector.close();
				}catch(IOException e) {
					errores.add("No se pudo cerrar " + ruta);
				}
			}
		}
		return audios;
		}
		
	private static void procesarLinea(String linea, int numeroLinea, ArrayList<Audio> audios, ArrayList<String> errores) {
		String[] partes = linea.split(";");
		for(int i = 0; i < partes.length; i++) {
			partes[i] = partes[i].trim();
		}
		try {
			Audio audio = AudioFactory.crearAudio(partes);
			audio.setDuracionSegundos(obtenerDuracion(audio.getRutaSonido()));
			if(!new File(audio.getRutaSonido()).isFile()) {
				errores.add("Linea " + numeroLinea + ": no se encontro el sonido " + audio.getRutaSonido());
			}
			audios.add(audio);
		}catch(IllegalArgumentException e) {
			errores.add("Linea " + numeroLinea + ": " + e.getMessage());
		}
	}
	
	private static double obtenerDuracion(String ruta) {
		File archivo = new File(ruta);
		if(!archivo.isFile()) {
			return 0;
		}
		AudioInputStream flujo = null;
		try {
			flujo = AudioSystem.getAudioInputStream(archivo);
			long frames = flujo.getFrameLength();
			float frecuencia = flujo.getFormat().getFrameRate();
			if(frames <= 0 || frecuencia <= 0) {
				return 0;
			}
			return frames / frecuencia;
		}catch(UnsupportedAudioFileException e) {
			return 0;
		}catch(IOException e) {
			return 0;
		}finally {
			if(flujo != null) {
				try {
					flujo.close();
				}catch(IOException e) {
					System.out.println("No se pudo cerrar el archivo: " + ruta);
				}
			}
		}
	}
}
