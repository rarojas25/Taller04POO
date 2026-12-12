//Rocío Rojas R - 21.694.049-0 - ICCI - https://github.com/rarojas25/Taller04POO



package spootify;

import java.util.ArrayList;

import javax.swing.JOptionPane;

import spootify.gui.VentanaPrincipal;
import spootify.singleton.Biblioteca;

public class Main {
	public static void main(String[]args) {
	
		Biblioteca biblioteca = Biblioteca.getInstancia();
		biblioteca.cargarDesdeArchivo("biblioteca.txt");
		
		VentanaPrincipal ventana = new VentanaPrincipal();
		ventana.setVisible(true);
		
		ArrayList<String> errores = biblioteca.getErrores();
		if(!errores.isEmpty()) {
			String mensaje = "Hubo problemas al cargar la biblioteca: \n";
			for(int i = 0; i < errores.size(); i++) {
				mensaje += "- " + errores.get(i) + "\n";
			}
			JOptionPane.showMessageDialog(ventana, mensaje, "Aviso", JOptionPane.WARNING_MESSAGE);
		}
	}
}
