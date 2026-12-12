package spootify.gui;

import java.awt.*;
import javax.swing.*;

public class Estilo {
	
	public static final Color FONDO = new Color(10, 17, 30);
	public static final Color PANEL = new Color(20, 32, 54);
	public static final Color TEXTO = new Color(235, 242, 250);
	public static final Color TEXTO_SUAVE = new Color(148, 168, 196);
	public static final Color AZUL = new Color(56, 189, 248);
	
	public static final Font FUENTE_NORMAL = new Font("SansSerif", Font.PLAIN, 14);
	public static final Font FUENTE_NEGRITA = new Font("SansSerif", Font.BOLD, 14);
	public static final Font FUENTE_TITULO = new Font("SansSerif", Font.BOLD, 24);
	public static final Font FUENTE_GRANDE = new Font("SansSerif", Font.BOLD, 20);

	public static void aplicarTema() {
		UIManager.put("Panel.background", FONDO);
		UIManager.put("Label.foreground", TEXTO);
		UIManager.put("OptionPane.background", FONDO);
		UIManager.put("OptionPane.messageForeground", TEXTO);
		UIManager.put("TabbedPane.background", FONDO);
		UIManager.put("TabbedPane.foreground", TEXTO);
		UIManager.put("TabbedPane.selected", PANEL);
		UIManager.put("TabbedPane.contentAreaColor", FONDO);
		UIManager.put("TabbedPane.focus", FONDO);
	}
	
	public static JButton crearBoton(String texto) {
		
		JButton boton = new JButton(texto);
		boton.setBackground(AZUL);
		boton.setForeground(Color.BLACK);
		boton.setFont(FUENTE_NEGRITA);
		boton.setFocusPainted(false);
		return boton;
	}
	
	public static JLabel crearEtiqueta(String texto, Font fuente, Color color) {
		JLabel etiqueta = new JLabel(texto);
		etiqueta.setFont(fuente);
		etiqueta.setForeground(color);
		return etiqueta;
	}
	
	public static void estilizarLista(JList<?> lista) {
		lista.setBackground(PANEL);
		lista.setForeground(TEXTO);
		lista.setSelectionBackground(AZUL);
		lista.setSelectionForeground(Color.BLACK);
		lista.setFont(FUENTE_NORMAL);
	}
	
	public static JScrollPane crearScrollConTitulo(JList<?> lista, String titulo) {
		JScrollPane scroll = new JScrollPane(lista);
		scroll.setBorder(BorderFactory.createTitledBorder(
				BorderFactory.createLineBorder(AZUL), titulo, 
				javax.swing.border.TitledBorder.LEFT, javax.swing.border.TitledBorder.TOP, 
				FUENTE_NEGRITA, AZUL));
		scroll.getViewport().setBackground(PANEL);
		return scroll;
	}
	
	public static String formatearTiempo(double segundos) {
		int total = (int) segundos;
		int minutos = total / 60;
		int resto = total % 60;
		if(resto < 10) {
			return minutos + ":0" + resto;
		}
		
		return minutos + ":" + resto;
	}
}
