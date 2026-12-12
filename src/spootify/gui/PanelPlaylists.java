package spootify.gui;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.ListSelectionModel;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;

import spootify.dominio.Cancion;
import spootify.dominio.Playlist;
import spootify.logica.Reproductor;
import spootify.singleton.Biblioteca;

public class PanelPlaylists extends JPanel{

	private Reproductor reproductor;
	private Runnable alReproducir;
	private DefaultListModel<Playlist> modeloPlaylists;
	private JList<Playlist> listaPlaylists;
	private DefaultListModel<Cancion> modeloContenido;
	private JList<Cancion> listaContenido;
	private DefaultListModel<Cancion> modeloCanciones;
	private JList<Cancion> listaCanciones;
	
	public PanelPlaylists(Reproductor reproductor, Runnable alReproducir) {
		this.reproductor = reproductor;
		this.alReproducir = alReproducir;
		setLayout(new BorderLayout(10, 10));
		setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
		crearComponentes();
		actualizar();
	}
	
	private void crearComponentes() {
		modeloPlaylists = new DefaultListModel<Playlist>();
		listaPlaylists = new JList<Playlist>(modeloPlaylists);
		listaPlaylists.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		Estilo.estilizarLista(listaPlaylists);
		listaPlaylists.addListSelectionListener(new ListSelectionListener() {
			public void valueChanged(ListSelectionEvent e) {
				mostrarContenido();
			}
		});
		
		modeloContenido = new DefaultListModel<Cancion>();
		listaContenido = new JList<Cancion>(modeloContenido);
		listaContenido.setCellRenderer(new RenderizadorAudio());
		Estilo.estilizarLista(listaContenido);
		
		modeloCanciones = new DefaultListModel<Cancion>();
		listaCanciones = new JList<Cancion>(modeloCanciones);
		listaCanciones.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
		listaCanciones.setCellRenderer(new RenderizadorAudio());
		Estilo.estilizarLista(listaCanciones);
		
		JPanel columnas = new JPanel(new GridLayout(1, 3, 10, 0));
		columnas.add(Estilo.crearScrollConTitulo(listaPlaylists, "Mis playlist"));
		columnas.add(Estilo.crearScrollConTitulo(listaContenido, "Contenido de la playlist"));
		columnas.add(Estilo.crearScrollConTitulo(listaCanciones, "Canciones de la biblioteca"));
		add(columnas, BorderLayout.CENTER);
		
		JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
		JButton botonNueva = Estilo.crearBoton("Nueva playlist");
		botonNueva.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				crearPlaylist();
			}
		});
		JButton botonAgregar = Estilo.crearBoton("Agregar canciones seleccionadas");
		botonAgregar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				agregarCanciones();
			}
		});
		JButton botonQuitar = Estilo.crearBoton("Quitar de la playlist");
		botonQuitar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				quitarCancion();
			}
		});
		JButton botonReproducir = Estilo.crearBoton("Reproducir playlist");
		botonReproducir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				reproducirPlaylist();
			}
		});
		botones.add(botonNueva);
		botones.add(botonAgregar);
		botones.add(botonQuitar);
		botones.add(botonReproducir);
		add(botones, BorderLayout.SOUTH);
	}
	
	public void actualizar() {
		int seleccionada = listaPlaylists.getSelectedIndex();
		modeloPlaylists.clear();
		
		ArrayList<Playlist> playlists = Biblioteca.getInstancia().getPlaylists();
		
		for(int i = 0; i < playlists.size(); i++) {
			modeloPlaylists.addElement(playlists.get(i));
		}
		if(seleccionada >= 0 && seleccionada < modeloPlaylists.size()) {
			listaPlaylists.setSelectedIndex(seleccionada);
		}
		modeloCanciones.clear();
		ArrayList<Cancion> canciones = Biblioteca.getInstancia().getCanciones();
		for(int i = 0; i < canciones.size(); i++) {
			modeloCanciones.addElement(canciones.get(i));
		}
		mostrarContenido();
	}
	
	private void mostrarContenido() {
		modeloContenido.clear();
		Playlist playlist = listaPlaylists.getSelectedValue();
		if(playlist == null) {
			return;
		}
		ArrayList<Cancion> canciones = playlist.getCanciones();
		for(int i = 0; i < canciones.size(); i++) {
			modeloContenido.addElement(canciones.get(i));
		}
	}
	
	private void crearPlaylist() {
		String nombre = JOptionPane.showInputDialog(this, "Nombre de la nueva playlist: ");
		if(nombre == null) {
			return;
		}
		try {
			Biblioteca.getInstancia().crearPlaylist(nombre);
			actualizar();
			listaPlaylists.setSelectedIndex(modeloPlaylists.size() - 1);
		}catch(IllegalArgumentException e) {
			JOptionPane.showMessageDialog(this, e.getMessage(), "No se pudo crear", JOptionPane.WARNING_MESSAGE);
		}
	}
	
	private void agregarCanciones() {
		Playlist playlist = listaPlaylists.getSelectedValue();
		if(playlist == null){
			JOptionPane.showMessageDialog(this, "Primero selecciona o crea una playlist.");
			return;
		}
		ArrayList<Cancion> elegidas = new ArrayList<Cancion>(listaCanciones.getSelectedValuesList());
		if(elegidas.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Selecciona canciones en la columna de la derecha");
			return;
		}
		for(int i = 0; i < elegidas.size(); i++) {
			playlist.agregarCancion(elegidas.get(i));
		}
		int indice = listaPlaylists.getSelectedIndex();
		actualizar();
		listaPlaylists.setSelectedIndex(indice);
	}
	
	private void quitarCancion() {
		Playlist playlist = listaPlaylists.getSelectedValue();
		Cancion cancion = listaContenido.getSelectedValue();
		if(playlist == null || cancion == null) {
			JOptionPane.showMessageDialog(this, "Selecciona una canción dentro de la playlist.");
			return;
		}
		playlist.quitarCancion(cancion);
		int indice = listaPlaylists.getSelectedIndex();
		actualizar();
		listaPlaylists.setSelectedIndex(indice);
	}
	
	private void reproducirPlaylist() {
		Playlist playlist = listaPlaylists.getSelectedValue();
		if(playlist == null) {
			JOptionPane.showMessageDialog(this, "Selecciona una playlist para reproducir.");
			return;
		}
		reproductor.reproducirPlaylist(playlist);
		if(reproductor.getAudioActual() != null) {
			alReproducir.run();
		}
	}
}
