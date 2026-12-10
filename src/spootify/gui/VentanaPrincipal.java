package spootify.gui;

import java.awt.Component;
import java.awt.Dimension;

import javax.swing.JFrame;
import javax.swing.JTabbedPane;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

import spootify.logica.Reproductor;

public class VentanaPrincipal extends JFrame{
	private JTabbedPane pestanas;
	private PanelPlaylists panelPlaylists;
	private PanelReproductor panelReproductor;
	private PanelWrapped panelWrapped;
	
	public VentanaPrincipal() {
		super("SPOOtify");
		Estilo.aplicarTema();
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(1000, 650);
		setMinimumSize(new Dimension(900, 600));
		setLocationRelativeTo(null);
		
		Reproductor reproductor = new Reproductor();
		panelReproductor = new PanelReproductor(reproductor);
		
		Runnable irAlReproductor = new Runnable() {
			public void run() {
				pestanas.setSelectedComponent(panelReproductor);
			}
		};
		PanelBiblioteca panelBiblioteca = new PanelBiblioteca(reproductor, irAlReproductor);
		panelPlaylists = new PanelPlaylists(reproductor, irAlReproductor);
		PanelEcualizador panelEcualizador = new PanelEcualizador(reproductor);
		panelWrapped = new PanelWrapped(reproductor);
		
		pestanas = new JTabbedPane();
		pestanas.setFont(Estilo.FUENTE_NEGRITA);
		pestanas.addTab("Biblioteca", panelBiblioteca);
		pestanas.addTab("Playlists", panelPlaylists);
		pestanas.addTab("Reproductor", panelReproductor);
		pestanas.addTab("Ecualizador", panelEcualizador);
		pestanas.addTab("Wrapped", panelWrapped);
		pestanas.addChangeListener(new ChangeListener() {
			public void stateChanged(ChangeEvent e) {
				Component seleccionada = pestanas.getSelectedComponent();
				if(seleccionada == panelPlaylists) {
					panelPlaylists.actualizar();
				}
				if(seleccionada == panelWrapped) {
					panelWrapped.actualizar();
				}
			}
		});
		add(pestanas);
	}
}
