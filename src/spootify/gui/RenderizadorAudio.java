package spootify.gui;



import java.awt.Component;

import javax.swing.BorderFactory;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JList;

import spootify.dominio.Audio;

public class RenderizadorAudio extends DefaultListCellRenderer {

	@Override
	public Component getListCellRendererComponent(JList<?> lista, Object valor, int indice, 
			boolean seleccionado, boolean tieneFoco) {
			super.getListCellRendererComponent(lista, valor, indice, seleccionado, tieneFoco);
			if(valor instanceof Audio) {
				Audio audio = (Audio) valor;
				setText(audio.getDescripcion() + " (" + Estilo.formatearTiempo(audio.getDuracionSegundos()) + ")");	
			}
			setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 8));
			return this;
			
	}
}
