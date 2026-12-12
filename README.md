# SPOOtify — Reproductor de Audio Local

Aplicación de escritorio en Java con interfaz gráfica (Swing) que permite reproducir canciones y episodios de podcast locales desde un archivo de biblioteca, crear y administrar playlists, ecualizar el sonido en tiempo real, visualizar los decibeles en pantalla y consultar estadísticas de reproducción estilo Wrapped.

## Integrantes

- *Nombre:* Rocío Azucena Rojas Robledo
- *RUT:* 21.694.049-0
- *Carrera:* Ingeniería Civil en Computación e Informática (ICCI)
- *GitHub:* rarojas25 - https://github.com/rarojas25/Taller04POO

## Requisitos del entorno

- *Java JDK:* 17 o superior (solo librerías estándar: javax.swing, java.awt, javax.sound.sampled, javax.imageio).
- *IDE recomendado:* Eclipse IDE (estructura de proyecto estándar en la raíz).
- *Archivos de audio:* Formato .wav (PCM de 16 bits, mono o estéreo) ubicados en la carpeta sonidos/.
- *Archivos de portada:* Imágenes .jpeg, .jpg o .png ubicadas en la carpeta portadas/.

## Estructura del proyecto

```text
Taller04POO/
├── src/
│   └── spootify/
│       ├── Main.java                         # Punto de entrada de la aplicación
│       ├── dominio/
│       │   ├── Audio.java                    # Clase abstracta base para audios
│       │   ├── Cancion.java                  # Subclase de Audio para canciones
│       │   ├── EpisodioPodcast.java          # Subclase de Audio para episodios de podcast
│       │   ├── Playlist.java                 # Agrupación de canciones creadas por el usuario
│       │   └── Podcast.java                  # Agrupación ordenada de episodios de un podcast
│       ├── factory/
│       │   └── AudioFactory.java             # Patrón Factory para instanciar Cancion o EpisodioPodcast
│       ├── gui/
│       │   ├── Estilo.java                   # Paleta de colores, fuentes y helpers de Swing
│       │   ├── PanelBiblioteca.java          # Listado, búsqueda y selección de audios
│       │   ├── PanelEcualizador.java         # Selección de presets y barras de bandas
│       │   ├── PanelImagen.java              # Carga y dibujo de portadas con respaldo por defecto
│       │   ├── PanelPlaylists.java           # Creación, edición y reproducción de playlists
│       │   ├── PanelReproductor.java         # Controles de reproducción, progreso, portada y onda
│       │   ├── PanelWrapped.java             # Vista de estadísticas de escucha
│       │   ├── RenderizadorAudio.java        # Formato de celdas en listas de audios
│       │   ├── VentanaPrincipal.java         # Ventana principal con pestañas
│       │   └── Visualizador.java             # Gráfico 2D en movimiento de decibeles (dB)
│       ├── logica/
│       │   ├── AnalizadorAudio.java          # Cálculo de RMS y decibeles sobre muestras PCM
│       │   ├── Estadisticas.java             # Registro de tiempo, reproducciones y saltos
│       │   ├── LectorBiblioteca.java         # Lectura y validación de biblioteca.txt
│       │   ├── OyenteReproductor.java        # Interfaz de notificación entre lógica y GUI
│       │   └── Reproductor.java              # Control de Clip, cola, modos, presets y podcasts
│       ├── singleton/
│       │   └── Biblioteca.java               # Patrón Singleton que centraliza audios, podcasts y playlists
│       ├── strategy/
│       │   ├── CatalogoPresets.java          # Creación de los 8 presets del ecualizador
│       │   ├── ModoAleatorio.java            # Estrategia de orden aleatorio
│       │   ├── ModoNormal.java               # Estrategia de orden original de la playlist
│       │   ├── ModoPorDuracion.java          # Estrategia de orden por duración ascendente
│       │   ├── ModoReproduccion.java         # Interfaz Strategy para modos de reproducción
│       │   ├── PresetEcualizador.java        # Interfaz Strategy para procesamiento de audio
│       │   └── PresetPorBandas.java          # Procesamiento de graves, medios y agudos por muestra
│       └── visitor/
│           ├── ContadorVisitante.java        # Visitante que contabiliza canciones, artistas y podcasts
│           └── VisitanteAudio.java           # Interfaz Visitor para recorrer audios
├── sonidos/                                  # Archivos .wav de dominio público
├── portadas/                                 # Imágenes de portada (.jpeg / .jpg / .png)
├── biblioteca.txt                            # Catálogo inicial de canciones y podcasts
├── Diagrama de Clases UML - SPOOtify.pdf     # Diagrama de clases UML
├── Modelo de Dominio - SPOOtify.pdf          # Modelo de dominio
└── README.md                                 # Documentación del proyecto
