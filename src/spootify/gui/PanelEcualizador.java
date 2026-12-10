package spootify.gui;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JProgressBar;
import javax.swing.JRadioButton;
import javax.swing.SwingConstants;

import spootify.logica.Reproductor;
import spootify.strategy.CatalogoPresets;
import spootify.strategy.PresetEcualizador;

public class PanelEcualizador extends JPanel {

	private Reproductor reproductor;
	private JProgressBar barraGraves;
	private JProgressBar barraMedios;
	private JProgressBar barraAgudos;
	private JLabel valorGraves;
	private JLabel valorMedios;
	private JLabel valorAgudos;
	private JLabel etiquetaPreset;
	
	
	public PanelEcualizador(Reproductor reproductor) {
		this.reproductor = reproductor;
		setLayout(new BorderLayout(20, 20));
		setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
		crearComponentes();
		mostrarBandas(reproductor.getPresetActual());
	}
	
	private void crearComponentes() {
		etiquetaPreset = Estilo.crearEtiqueta(" ", Estilo.FUENTE_TITULO, Estilo.VERDE);
		add(etiquetaPreset, BorderLayout.NORTH);
		
		ArrayList<PresetEcualizador> presets = CatalogoPresets.crearPreset();
		JPanel panelPresets = new JPanel(new GridLayout(presets.size(), 1, 0, 5));
		panelPresets.setBorder(BorderFactory.createTitledBorder(
				BorderFactory.createLineBorder(Estilo.VERDE), "Presets", 
				javax.swing.border.TitledBorder.LEFT, javax.swing.border.TitledBorder.TOP,
				Estilo.FUENTE_NEGRITA, Estilo.VERDE));
		
		ButtonGroup grupo = new ButtonGroup();
		for(int i = 0; i < presets.size(); i++) {
			final PresetEcualizador preset = presets.get(i);
			JRadioButton boton = new JRadioButton(preset.getNombre());
			boton.setFont(Estilo.FUENTE_NORMAL);
			boton.setForeground(Estilo.TEXTO);
			boton.setBackground(Estilo.FONDO);
			boton.setFocusPainted(false);
			if(i == 0) {
				boton.setSelected(true);
			}
			boton.addActionListener(new ActionListener() {
				public void actionPerformed(ActionEvent e) {
					reproductor.setPreset(preset);
					mostrarBandas(preset);
				}
			});
			grupo.add(boton);
			panelPresets.add(boton);
		}
		add(panelPresets, BorderLayout.WEST);
		
		barraGraves =  crearBarra();
		barraMedios = crearBarra();
		barraAgudos = crearBarra();
		valorGraves = Estilo.crearEtiqueta(" ", Estilo.FUENTE_GRANDE, Estilo.TEXTO);
		valorMedios = Estilo.crearEtiqueta(" ", Estilo.FUENTE_GRANDE, Estilo.TEXTO);
		valorAgudos = Estilo.crearEtiqueta(" ", Estilo.FUENTE_GRANDE, Estilo.TEXTO);

		JPanel panelBandas = new JPanel(new GridLayout(1, 3, 20, 0));
		panelBandas.add(crearColumna(barraGraves, valorGraves, "Graves"));
		panelBandas.add(crearColumna(barraMedios, valorMedios, "Medios"));
		panelBandas.add(crearColumna(barraAgudos, valorAgudos, "Agudos"));
		add(panelBandas, BorderLayout.CENTER);
	}
	
	private JProgressBar crearBarra() {
		JProgressBar barra = new JProgressBar(SwingConstants.VERTICAL, 0, 20);
		barra.setForeground(Estilo.VERDE);
		barra.setBackground(Estilo.PANEL);
		barra.setBorderPainted(false);
		return barra;
	}
	
	private JPanel crearColumna(JProgressBar barra, JLabel valor, String nombre) {
		JPanel columna = new JPanel(new BorderLayout(0, 8));
		valor.setHorizontalAlignment(SwingConstants.CENTER);
		JLabel etiquetaNombre = Estilo.crearEtiqueta(nombre, Estilo.FUENTE_NEGRITA, Estilo.TEXTO_SUAVE);
		etiquetaNombre.setHorizontalAlignment(SwingConstants.CENTER);
		columna.add(valor, BorderLayout.NORTH);
		columna.add(barra, BorderLayout.CENTER);
		columna.add(etiquetaNombre, BorderLayout.SOUTH);
		return columna;
	}
	
	private void mostrarBandas(PresetEcualizador preset) {
		double[] bandas = preset.getBandas();
		barraGraves.setValue((int) Math.round(bandas[0] - 10));
		barraMedios.setValue((int) Math.round(bandas[1] - 10));
		barraAgudos.setValue((int) Math.round(bandas[2] - 10));
		valorGraves.setText("x" + bandas[0]);
		valorMedios.setText("x" + bandas[1]);
		valorAgudos.setText("x" + bandas[2]);
		etiquetaPreset.setText("Preset actual: " + preset.getNombre());


	}
}
