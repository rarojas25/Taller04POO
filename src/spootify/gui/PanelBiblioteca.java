package spootify.gui;

import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.event.*;

import spootify.dominio.*;
import spootify.logica.Reproductor;
import spootify.singleton.Biblioteca;

public class PanelBiblioteca extends JPanel{
	
	private Reproductor reproductor;
	private Runnable alReproducir;
	private JTextField campoBusqueda;
	private DefaultListModel<Audio> modeloLista;
	private JList<Audio> listaAudios;
	
	public PanelBiblioteca(Reproductor reproductor, Runnable alReproducir) {
		this.reproductor = reproductor;
		this.alReproducir = alReproducir;
		setLayout(new BorderLayout(10, 10));
		setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
		crearComponentes();
		filtrar();
	}
	
	private void crearComponentes() {
		JPanel panelBusqueda = new JPanel(new BorderLayout(10, 0));
		panelBusqueda.add(Estilo.crearEtiqueta("Buscar (titulo, artista o género): ", Estilo.FUENTE_NEGRITA, Estilo.TEXTO), BorderLayout.WEST);
		campoBusqueda = new JTextField();
		campoBusqueda.setFont(Estilo.FUENTE_NORMAL);
		campoBusqueda.addActionListener(new ActionListener(){
			public void actionPerformed(ActionEvent e) {
				filtrar();
			}
		});
		
		campoBusqueda.getDocument().addDocumentListener(new DocumentListener() {
			
			public void insertUpdate(DocumentEvent e) {
				filtrar();
			}
			public void removeUpdate(DocumentEvent e) {
				filtrar();
			}
			public void changedUpdate(DocumentEvent e) {
				filtrar();
			}
		});
		
		panelBusqueda.add(campoBusqueda, BorderLayout.CENTER);
		add(panelBusqueda, BorderLayout.NORTH);
		
		modeloLista = new DefaultListModel<Audio>();
		listaAudios = new JList<Audio>(modeloLista);
		listaAudios.setSelectionMode(ListSelectionModel.MULTIPLE_INTERVAL_SELECTION);
		listaAudios.setCellRenderer(new RenderizadorAudio());
		Estilo.estilizarLista(listaAudios);
		listaAudios.addMouseListener(new MouseAdapter() {
			public void mouseClicked(MouseEvent e) {
				if(e.getClickCount() == 2) {
					reproducirSeleccionado();
				}
			}
		});
		add(Estilo.crearScrollConTitulo(listaAudios, "Biblioteca"), BorderLayout.CENTER);
		
		JPanel panelBotones = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 5));
		JButton botonReproducir = Estilo.crearBoton("Reproducir");
		botonReproducir.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				reproducirSeleccionado();
			}
		});
		
		JButton botonAgregar = Estilo.crearBoton("Agregar playlist");
		botonAgregar.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {
				agregarSeleccionadosAPlaylist();
			}
		});
		
		panelBotones.add(botonReproducir);
		panelBotones.add(botonAgregar);
		panelBotones.add(Estilo.crearEtiqueta("(Tip: doble click para reproducir)", 
				Estilo.FUENTE_NORMAL, Estilo.TEXTO_SUAVE));
		add(panelBotones, BorderLayout.SOUTH);
		
	}
		
	private void filtrar() {
		ArrayList<Audio> resultado = Biblioteca.getInstancia().buscar(campoBusqueda.getText());
		modeloLista.clear();
		for(int i = 0; i < resultado.size(); i++) {
			modeloLista.addElement(resultado.get(i));
		}
	}

	private void reproducirSeleccionado() {
		Audio audio = listaAudios.getSelectedValue();
		if(audio == null) {
			JOptionPane.showMessageDialog(this, "Selecciona un audio de la lista.");
			return;
		}
		reproductor.reproducirAudio(audio);
		alReproducir.run();
	}
	
	private void agregarSeleccionadosAPlaylist() {
		ArrayList<Audio> seleccionados = new ArrayList<Audio>(listaAudios.getSelectedValuesList());
		if(seleccionados.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Selecciona al menos una canción de la lista");
			return;
		}
		ArrayList<Playlist> playlists = Biblioteca.getInstancia().getPlaylists();
		if(playlists.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Primero crea una playlist en la pestaña Playlists.");
			return;
		}
		Playlist[] opciones = playlists.toArray(new Playlist[0]);
		Object elegida = JOptionPane.showInputDialog(this, "Elige la playlist: ", "Agregar a playlist",
				JOptionPane.QUESTION_MESSAGE, null, opciones, opciones[0]);
		
		if(elegida == null) {
			return;
		}
		Playlist playlist = (Playlist) elegida;
		int agregadas = 0;
		int repetidas = 0;
		int podcasts = 0;
		
		for(int i = 0; i < seleccionados.size(); i++) {
			if(seleccionados.get(i) instanceof Cancion) {
				if(playlist.agregarCancion((Cancion) seleccionados.get(i))) {
					agregadas++;
				}else {
					repetidas++;
				}
			}else {
				podcasts++;
			}
		}
		String mensaje = "Canciones agregadas a \"" + playlist.getNombre() + "\": " + agregadas;
		if(repetidas > 0) {
			mensaje += "\nYa estaban en la playlist: " + repetidas; 
		}
		if(podcasts > 0) {
			mensaje += "\nLos podcasts no se pueden agregar a una playlist: " + podcasts; 
		}
		JOptionPane.showMessageDialog(this, mensaje);
	}
}
