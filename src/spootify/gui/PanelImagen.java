package spootify.gui;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.*;
import javax.imageio.ImageIO;
import javax.swing.JPanel;

public class PanelImagen extends JPanel{
	
	private BufferedImage imagen;
	private BufferedImage imagenPorDefecto;
	
	public PanelImagen() {
		setPreferredSize(new Dimension(260,260));
		setBackground(Estilo.FONDO);
		imagenPorDefecto = crearImagenPorDefecto();
		imagen = imagenPorDefecto;
		
	}
	
	public void cargarImagen(String ruta) {
		BufferedImage leida = null;
		if(ruta != null) {
			try {
				leida = ImageIO.read(new File(ruta));
			}catch(IOException e) {
				leida = null;
			}catch(RuntimeException e) {
				leida = null;
			}
		}
		
		if(leida == null) {
			imagen = imagenPorDefecto;
		}else {
			imagen = leida;
		}
		repaint();
	}
	
	public void mostrarPorDefecto() {
		imagen = imagenPorDefecto;
		repaint();
	}
	
	private BufferedImage crearImagenPorDefecto() {
		BufferedImage dibujo = new BufferedImage(300, 300, BufferedImage.TYPE_INT_RGB);
		Graphics2D g2 = dibujo.createGraphics();
		g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
		g2.setPaint(new GradientPaint(0, 0, Estilo.VERDE, 300, 300, new Color(10, 60, 30)));
		g2.fillRect(0, 0, 300, 300);
		g2.setColor(Color.WHITE);
		g2.setFont(new Font("SansSerif", Font.BOLD, 40));
		g2.drawString("SPOOtify", 40, 165);
		g2.dispose();
		return dibujo;
	}
	
	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2 = (Graphics2D) g;
		g2.setRenderingHint (RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
		int lado = Math.min(getWidth(), getHeight());
		int x = (getWidth() - lado) / 2;
		int y = (getHeight() - lado) / 2;
		g2.drawImage(imagen, x, y, lado, lado, null);
	}
}

