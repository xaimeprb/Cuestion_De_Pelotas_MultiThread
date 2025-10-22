/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.Component;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.io.File;
import java.util.Random;
import javax.swing.ImageIcon;
import javax.swing.JComponent;
import javax.swing.JFileChooser;
import modelo.ModeloJuego;
import modelo.Pelota;
import vista.VentanaPelotas;

/**
 * Clase controladora de las Pelotas
 * @author Jaime Pérez Roget Blanco
 * @since 22/10/2025
 */
public class ControladorPelotas {
    
    private final ModeloJuego modelo;
    private final VentanaPelotas vista;
    private final Random r = new Random();
    
    private Pelota pelotaJugador;
    
    public ControladorPelotas(ModeloJuego modelo, VentanaPelotas vista) {
    this.modelo = modelo;
    this.vista = vista;

    vista.getBtnAnadir().addActionListener(e -> {
        crearPelotaAleatoria(false, null);
        vista.devolverFocoArena();
    });

    vista.getBtnDepredadora().addActionListener(e -> {
        crearPelotaAleatoria(true, null);
        vista.devolverFocoArena();
    });

    vista.getBtnImagen().addActionListener(e -> {
        crearPelotaConImagen(vista);
        vista.devolverFocoArena();
    });

    vista.getBtnPausar().addActionListener(e -> {
        
        boolean pausado = alternarPausa();
        
        if (pausado) {
                
                vista.getBtnPausar().setText("REANUDAR");
                System.out.println("La aplicación etá en pausa, puedes reanudarla");
                
            } else {
                
                vista.getBtnPausar().setText("PAUSAR");
                System.out.println("La aplicación se está ejecutando, puedes usarla");
                
            }
        
        vista.devolverFocoArena();
        
    });

    // Teclado
    vista.getArena().setFocusable(true);
    vista.getArena().requestFocusInWindow();
    vista.getArena().addKeyListener(new KeyAdapter() {
        
        @Override
        public void keyPressed(KeyEvent e) {
            
            if (pelotaJugador == null){
            
                return; // Si aún no hay jugadora, no hacemos nada
                
            }  
            
            int v = 4; // Velocidad fija para control con teclas
            
            int codigo = e.getKeyCode();
            
            switch (codigo) {
                
                case KeyEvent.VK_LEFT:
                    
                    pelotaJugador.setDireccion(-v, 0);
                    
                    break;
                case KeyEvent.VK_RIGHT:
                    
                    pelotaJugador.setDireccion(v, 0);
                    
                    break;
                case KeyEvent.VK_UP:
                    
                    pelotaJugador.setDireccion(0, -v);
                    
                    break;
                case KeyEvent.VK_DOWN:
                    
                    pelotaJugador.setDireccion(0, v);
                    
                    break;
                default:
                    break;
            }
        }
    });
}
    
    public void inicializar() {
        
        pelotaJugador = crearPelota(true, false, null);
        
    }
    
    public void conectarTeclado(JComponent arena) {
        
        arena.addKeyListener(new KeyAdapter() {
            
            @Override
            public void keyPressed(KeyEvent e) {
                
                if (pelotaJugador == null) {
                
                    return;
                    
                } 
                
                int v = 4;
                
                switch (e.getKeyCode()) {
                    
                    case KeyEvent.VK_LEFT  -> pelotaJugador.setDireccion(-v, 0);
                    case KeyEvent.VK_RIGHT -> pelotaJugador.setDireccion( v, 0);
                    case KeyEvent.VK_UP    -> pelotaJugador.setDireccion(0, -v);
                    case KeyEvent.VK_DOWN  -> pelotaJugador.setDireccion(0,  v);
                    
                }
            }
        });
    }

    public boolean alternarPausa() {
        
        boolean nuevo = !modelo.isPausado();
        
        modelo.setPausado(nuevo);
        
        return nuevo;
        
    }

    /**
     * Opción que sale en pantalla, la cual creará una "pelota" con una imágen que el usuario podrá elegir buscándola en Explorador de Archivos
     * El usuario no elige la opción pero al crear la Pelota con imagen, ésta será "Jugadora" y "Depredadora"
     * @param parent recibe como parámetro el JFrame, es decir el componente padre sobre el que va a insertar la imagen
     */
    public void crearPelotaConImagen(Component parent) {
        
        JFileChooser fc = new JFileChooser();
        
        int res = fc.showOpenDialog(parent);
        
        if (res == JFileChooser.APPROVE_OPTION) {
            
            File f = fc.getSelectedFile();
            ImageIcon icono = new ImageIcon(f.getAbsolutePath());
            
            crearPelota(true, true, icono);
            
        }
    }

    public void crearPelotaAleatoria(boolean depredadora, ImageIcon icono) {
        
        crearPelota(false, depredadora, icono);
        System.out.println("ControladorPelotas - crearPelotaAleatoria");
        
    }
    
    public Pelota crearPelota(boolean esJugador, boolean esDepredadora, ImageIcon icono) {
    
        int diametro;
        int velPx = 2 + r.nextInt(3);
        int milis = 10 + r.nextInt(8);
        
        if (esDepredadora) {
            
            diametro = 40;
            
        } else {
            
            diametro = 10 + r.nextInt(26);
            
        }
        
        Pelota p = new Pelota(modelo, vista.getArena(), diametro, velPx, milis, esJugador, esDepredadora, icono);
    
        if (esJugador ) {
            
            pelotaJugador = p;
            
        }
        
        if (esDepredadora) {
            
            p.setDepredadora(true);
            
        }
        
        p.start();
        
        vista.getArena().requestFocusInWindow();
        
        return p;
        
    }
    
}