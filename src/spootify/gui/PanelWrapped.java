package spootify.gui;

import java.awt.*;
import javax.swing.*;
import spootify.logica.*;

class PanelWrapped extends JPanel{
	private Reproductor reproductor;
	private JLabel valorMinutos;
	private JLabel valorMasEscuchada;
	private JLabel valorMasSaltada;
	private JLabel valorArtista;
	private JLabel valorPodcast;
	
	public PanelWrapped(Reproductor reproductor) {
		this.reproductor = reproductor;
		setLayout(new BorderLayout(10,10));
		setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
		add(Estilo.crearEtiqueta("Tu SPOOtify Wrapped", Estilo.FUENTE_TITULO, Estilo.VERDE), BorderLayout.NORTH);
		
		valorMinutos = new JLabel();
		valorMasEscuchada = new JLabel();
		valorMasSaltada = new JLabel();
		valorArtista = new JLabel();
		valorPodcast = new JLabel();
		
		JPanel tarjetas = new JPanel(new GridLayout(5, 1, 0, 10));
		tarjetas.add(crearTarjeta("Minutos reproducidos", valorMinutos));
		tarjetas.add(crearTarjeta("Canción más escuchada", valorMasEscuchada));
		tarjetas.add(crearTarjeta("Canción más saltada", valorMasSaltada));
		tarjetas.add(crearTarjeta("Artista más escuchado", valorArtista));
		tarjetas.add(crearTarjeta("Podcast más escuchado", valorPodcast));
		add(tarjetas, BorderLayout.CENTER);
		actualizar();	
	}
	
	private JPanel crearTarjeta(String titulo, JLabel valor) {
		JPanel tarjeta = new JPanel(new BorderLayout());
		tarjeta.setBackground(Estilo.PANEL);
		tarjeta.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createLineBorder(Estilo.VERDE), 
				BorderFactory.createEmptyBorder(8, 15, 8, 15)));
		valor.setFont(Estilo.FUENTE_GRANDE);
		valor.setForeground(Estilo.TEXTO);
		tarjeta.add(Estilo.crearEtiqueta(titulo, Estilo.FUENTE_NORMAL, Estilo.TEXTO_SUAVE), BorderLayout.NORTH);
		tarjeta.add(valor, BorderLayout.CENTER);
		return tarjeta;
	}
	
	public void actualizar() {
		Estadisticas estadisticas = reproductor.getEstadisticas();
		valorMinutos.setText(String.format("%.1f minutos", reproductor.getMinutosEscuchados()));
		valorMasEscuchada.setText(estadisticas.getCancionesMasEscuchadas());
		valorMasSaltada.setText(estadisticas.getCancionMasSaltada());
		valorArtista.setText(estadisticas.getArtistaMasEscuchado());
		valorPodcast.setText(estadisticas.getPodcastMasEscuchado());
	}
	
}
