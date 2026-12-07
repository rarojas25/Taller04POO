package spootify.strategy;

import java.util.ArrayList;

public class CatalogoPresents {
	
	public static ArrayList<PresetEcualizador> crearPresent(){
		
		ArrayList<PresetEcualizador> present = new ArrayList<PresetEcualizador>();
		
		present.add(new PresetPorBandas("Flat", 1.0, 1.0, 1.0));
		present.add(new PresetPorBandas("Bass Boost", 2.0, 1.0, 1.0));
		present.add(new PresetPorBandas("High Boost", 1.0, 1.0, 2.0));
		present.add(new PresetPorBandas("Vocal", 0.6, 1.6, 0.8));
		present.add(new PresetPorBandas("Clásica", 1.2, 1.0, 1.5));
		present.add(new PresetPorBandas("Jazz", 1.4, 0.8, 1.2));
		present.add(new PresetPorBandas("Pop", 0.8, 1.4, 1.2));
		present.add(new PresetPorBandas("Rock", 1.8, 0.7, 1.6));
		return present;
	}
	
	public static PresetEcualizador crearPresetInicial() {
		return new PresetPorBandas("Flat", 1.0, 1.0, 1.0);
	}
}
