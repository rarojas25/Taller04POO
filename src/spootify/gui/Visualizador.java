package spootify.gui;

import java.awt.*;
import java.util.ArrayList;
import javax.swing.JPanel;
import spootify.logica.AnalizadorAudio;

public class Visualizador extends JPanel{
	
	private static final int MAX_PUNTOS = 100;
	private ArrayList<Double> historial;
	
	public Visualizador() {
	historial = new ArrayList<Double>();
	setBackground(Estilo.PANEL);
	}
	
	public void agregarValor(double decibeles) {
		historial.add(decibeles);
		if(historial.size() > MAX_PUNTOS) {
			historial.remove(0);
		}
		repaint();
	}
	
	public void reiniciar() {
		historial.clear();
		repaint();
	}
	
	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2 = (Graphics2D) g;
		g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		
		int margenIzq =  50;
		int margen = 15;
		int areaAncho = getWidth() - margenIzq - margen;
		int areaAlto = getHeight() - 2 * margen;
		double rango = -AnalizadorAudio.DB_MINIMO;
		
		g2.setStroke(new BasicStroke(1f));
			for(int db = 0; db >= AnalizadorAudio.DB_MINIMO; db -= 20) {
				int y = margen + (int) ((-db / rango) * areaAlto);
				g2.setColor(new Color(70, 70, 70));
				g2.drawLine(margenIzq, y, margenIzq + areaAncho, y);
				g2.setColor(Estilo.TEXTO_SUAVE);
				g2.drawString(db + "db", 8, y + 4);
			}
			
			int cantidad = historial.size();
			if(cantidad > 2) {
				return;
			}
			int[] xs = new int[cantidad];
			int[] ys = new int[cantidad];
			double paso = (double) areaAncho /(MAX_PUNTOS - 1);
			for(int i = 0; i < cantidad; i++) {
				xs[i] = margenIzq + areaAncho - (int) ((cantidad - 1 - i) * paso);
				ys[i] = margen + (int) ((-historial.get(i) / rango) * areaAlto);
			}
			g2.setStroke(new BasicStroke(2f));
			g2.setColor(Estilo.VERDE);
			g2.drawPolyline(xs, ys, cantidad);
	}
}
