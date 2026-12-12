package spootify.gui;

import java.awt.*;
import java.awt.event.*;
import javax.swing.*;

import spootify.dominio.Audio;
import spootify.logica.*;
import spootify.strategy.*;

public class PanelReproductor extends JPanel implements OyenteReproductor {
	private Reproductor reproductor;
	private PanelImagen panelPortada;
	private Visualizador visualizador;
	private JLabel etiquetaTitulo;
	private JLabel etiquetaSubtitulo;
	private JLabel etiquetaTiempo;
	private JProgressBar barraProgreso;
	private JButton botonPausa;
	private JComboBox<String> comboModo;
	private ModoReproduccion[] modos;
	private Timer temporizador;
	
	public PanelReproductor(Reproductor reproductor) {
		this.reproductor = reproductor;
		this.reproductor.setOyente(this);
		setLayout(new BorderLayout(10, 10));
		setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
		crearComponentes();
		mostrarAudio(null);
		
		temporizador = new Timer(50, new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				actualizarPantalla();
			}
		});
		temporizador.start();
	}
	
	private void crearComponentes() {
		etiquetaTitulo = Estilo.crearEtiqueta(" ", Estilo.FUENTE_TITULO, Estilo.TEXTO);
		etiquetaSubtitulo = Estilo.crearEtiqueta(" ", Estilo.FUENTE_NORMAL, Estilo.TEXTO_SUAVE);
		JPanel panelInfo = new JPanel();
		panelInfo.setLayout(new BoxLayout(panelInfo, BoxLayout.Y_AXIS));
		panelInfo.add(etiquetaTitulo);
		panelInfo.add(etiquetaSubtitulo);
		add(panelInfo, BorderLayout.NORTH);
		
		panelPortada = new PanelImagen();
		visualizador = new Visualizador();
		visualizador.setBorder(BorderFactory.createLineBorder(Estilo.VERDE));
		JPanel panelCentro = new JPanel(new GridLayout(1, 2, 15, 0));
		panelCentro.add(panelPortada);
		panelCentro.add(visualizador);
		add(panelCentro, BorderLayout.CENTER);
		
		barraProgreso = new JProgressBar(0, 1000);
		barraProgreso.setForeground(Estilo.VERDE);
		barraProgreso.setBackground(Estilo.PANEL);
		barraProgreso.setBorderPainted(false);
		etiquetaTiempo = Estilo.crearEtiqueta("0:00 / 0:00", Estilo.FUENTE_NORMAL, Estilo.TEXTO_SUAVE);
		JPanel panelProgreso = new JPanel(new BorderLayout(10, 0));
		panelProgreso.add(barraProgreso, BorderLayout.CENTER);
		panelProgreso.add(etiquetaTiempo, BorderLayout.EAST);
		
		JButton botonAnterior = Estilo.crearBoton("<< Anterior");
		botonAnterior.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				reproductor.anterior();
			}
		});
		
		botonPausa = Estilo.crearBoton("Pausar");
		botonPausa.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e) {
				reproductor.alternarPausa();
			}
		});
		
		JButton botonSiguiente = Estilo.crearBoton("Siguiente >>");
		botonSiguiente.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				reproductor.siguiente();
			}
		});
		
		modos = new ModoReproduccion[] { new ModoNormal(), new ModoAleatorio(), new ModoPorDuracion() };
		comboModo = new JComboBox<String>();
		for(int i = 0; i < modos.length; i++) {
			comboModo.addItem(modos[i].getNombre());
		}
		
		comboModo.setFont(Estilo.FUENTE_NORMAL);
		comboModo.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				int indice = comboModo.getSelectedIndex();
				if(indice >= 0) {
					reproductor.setModo(modos[indice]);
				}
			}
		});
		JPanel panelControles = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
		panelControles.add(botonAnterior);
		panelControles.add(botonPausa);
		panelControles.add(botonSiguiente);
		panelControles.add(Estilo.crearEtiqueta("Modo de playlist:", Estilo.FUENTE_NORMAL, Estilo.TEXTO));
		panelControles.add(comboModo);
		
		JPanel panelSur = new JPanel(new BorderLayout(0, 10));
		panelSur.add(panelProgreso, BorderLayout.NORTH);
		panelSur.add(panelControles, BorderLayout.CENTER);
		add(panelSur, BorderLayout.SOUTH);
	}
	
	private void mostrarAudio(Audio audio) {
		visualizador.reiniciar();
		barraProgreso.setValue(0);
		etiquetaTiempo.setText("0:00 / 0:00");
		
		if(audio == null) {
			etiquetaTitulo.setText("Nada en reproducción");
			etiquetaSubtitulo.setText("Elige un audio en la Biblioteca o reproduce una playlist");
			panelPortada.mostrarPorDefecto();
			botonPausa.setText("Pausar");
		}else {
			etiquetaTitulo.setText(audio.getTitulo());
			etiquetaSubtitulo.setText(audio.getSubtitulo());
			panelPortada.cargarImagen(audio.getRutaPortada());
			botonPausa.setText("Pausa");
		}
	}
	private void actualizarPantalla() {
		reproductor.actualizar();
		if(reproductor.getAudioActual() == null) {
			return;
		}
		long actual = reproductor.getMicrosegundosActuales();
		long total = reproductor.getMicrosegundosTotales();
		if(total > 0) {
			barraProgreso.setValue((int) (actual * 1000 / total));
		}
		etiquetaTiempo.setText(Estilo.formatearTiempo(actual / 1000000.0) + " / " 
				+ Estilo.formatearTiempo(total / 1000000.0));
		if(reproductor.isPausado()) {
			botonPausa.setText("Reanudar");
		}else {
			botonPausa.setText("Pausar");
			visualizador.agregarValor(reproductor.getDecibelesActuales());
		}
	}
	
	@Override 
	public void audioCambiado(Audio audio) {
		mostrarAudio(audio);
	}
	
	@Override
	public void errorReproduccion(String mensaje) {
		JOptionPane.showMessageDialog(this, mensaje, "Error de reprodución", JOptionPane.WARNING_MESSAGE);
	}
	
}
