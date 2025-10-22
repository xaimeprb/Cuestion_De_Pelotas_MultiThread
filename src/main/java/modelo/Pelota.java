/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.util.List;
import java.util.Random;
import javax.swing.Icon;
import javax.swing.ImageIcon;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

/**
 * Hilo de ejecución para una pelota.
 * Se mueve, rebota, detecta colisiones y, si es depredadora, absorbe a otras.
 * @author Jaime Pérez Roget Blanco
 * @since 22/10/2025
 */
public class Pelota extends Thread {
    
    private final ModeloJuego modelo;
    private final JComponent arena;
    private JLabel etiqueta;
    
    private boolean enEjecucion = true;
    private boolean controlPorTeclado = true;
    private boolean esDepredador = true;
    
    private int posX, posY;
    private int velX, velY;
    private int diametro;
    private final int milisEspera; // Velocidad del hilo
    
    
    private final Random r = new Random();

    public Pelota(ModeloJuego modelo, JComponent arena, int diametro, int velocidad, int milisEspera, boolean controlPorTeclado, boolean esDepredador, ImageIcon icono) {

        this.modelo = modelo;
        this.arena = arena;
        this.diametro = Math.max(10, diametro);
        this.milisEspera = Math.max(1, milisEspera);
        this.controlPorTeclado = controlPorTeclado;
        this.esDepredador = esDepredador;

        int v = Math.max(1, velocidad);
        
        // Dirección en eje X
        if (r.nextBoolean()) {
            
            this.velX = v;   // Derecha
            
        } else {
            
            this.velX = -v;  // Izquierda
            
        }

        // Dirección en eje Y
        if (r.nextBoolean()) {
            
            this.velY = v;   // Abajo
            
        } else {
            
            this.velY = -v;  // Arriba
            
        }

        int maxX = Math.max(1, modelo.getAnchoArena() - this.diametro);
        int maxY = Math.max(1, modelo.getAltoArena() - this.diametro);
        this.posX = r.nextInt(maxX);
        this.posY = r.nextInt(maxY);

        etiqueta = new JLabel();
        etiqueta.setOpaque(false);
        etiqueta.setBounds(posX, posY, this.diametro, this.diametro);

        if (icono != null) {
            
            Image img = icono.getImage().getScaledInstance(this.diametro, this.diametro, Image.SCALE_SMOOTH);
            etiqueta.setIcon(new ImageIcon(img));
            
        } else {
            
            etiqueta.setText("●");
            etiqueta.setHorizontalAlignment(SwingConstants.CENTER);
            etiqueta.setForeground(new Color(r.nextFloat(), r.nextFloat(), r.nextFloat()));
            etiqueta.setFont(etiqueta.getFont().deriveFont(Font.BOLD, (float) this.diametro));
            
        }
        
        SwingUtilities.invokeLater(() -> arena.add(etiqueta));
     
    }
    
    public void setDireccion(int nuevaVX, int nuevaVY) { this.velX = nuevaVX; this.velY = nuevaVY; }

    public void setDepredadora(boolean valor) { this.esDepredador = valor; }
    
    public void detener() {
        
        enEjecucion = false;
                
        synchronized (modelo.getBloqueoPausa()) {
            
            modelo.getBloqueoPausa().notifyAll();
        
        }
        
        interrupt();
        
    }
        
    @Override
    public void run() {
        
        modelo.anadirPelota(this);
        
        try {
            
            while (enEjecucion) {
                
                modelo.waitMientrasPausado();

                mover();
                rebotarBordes();
                gestionarColisiones();

                SwingUtilities.invokeLater(() -> etiqueta.setLocation(posX, posY));
                
                Thread.sleep(milisEspera);
                
            }
            
        } catch (InterruptedException e) {
            
            System.err.println(Pelota.class.getName() + " ha sido interrumpida");
            
        } finally {
            
            SwingUtilities.invokeLater(() -> {
                
                arena.remove(etiqueta);
                arena.repaint();
                
            });
            
            modelo.eliminarPelota(this);
            
        }
    }
    
    private void mover() { posX += velX; posY += velY; }

    private void rebotarBordes() {
        
        int ancho = modelo.getAnchoArena();
        int alto  = modelo.getAltoArena();
        if (posX <= 0) { posX = 0; velX = Math.abs(velX); }
        if (posY <= 0) { posY = 0; velY = Math.abs(velY); }
        if (posX + diametro >= ancho) { posX = ancho - diametro; velX = -Math.abs(velX); }
        if (posY + diametro >= alto)  { posY = alto - diametro;  velY = -Math.abs(velY); }
        
    }

    /**
    * Comprueba si esta pelota choca con alguna otra del modelo.
    * Si hay colisión:
    *  - Si alguna es depredadora, la grande se come a la pequeña.
    *  - Si no, simplemente rebotan invirtiendo su dirección.
    */
   private void gestionarColisiones() {

       // Obtenemos la lista de pelotas del modelo
       List<Pelota> lista = modelo.getPelotas();
       
       for (int i = 0; i < lista.size(); i++) {

           Pelota otra = lista.get(i);
           
           if (otra == this) { // Si la pelota es ella misma no la comparamos
               
               continue;
           
           }
           
           if (intersectaCon(otra)) {

               // Si alguna de las dos es depredadora
               if (this.esDepredador || otra.esDepredador) {

                   Pelota grande;
                   Pelota pequena;

                   // Determinamos cuál es la más grande
                   if (this.diametro >= otra.diametro) {
                       
                       grande = this;
                       pequena = otra;
                       
                   } else {
                       
                       grande = otra;
                       pequena = this;
                       
                   }

                   // La grande le ponemos que crezca un 20% del tamaño de la pequeña
                   grande.crecer(pequena.diametro / 5);

                   // La pequeña desaparece del juego
                   pequena.detener();

               } else {

                   // Invertimos su dirección
                   velX = -velX;
                   velY = -velY;

                   // Movemos un poco para separarlas y evitar que queden pegadas
                   posX = posX + velX;
                   posY = posY + velY;
                   
               } 
            }
        }
    }


    /**
    * Comprueba si esta pelota choca con otra
    * Se compara la distancia entre sus centros con la suma de sus radios
    * @param otra pelota
    */
    private boolean intersectaCon(Pelota otra) {

        // Calculamos el centro de esta pelota
        int centroX1 = posX + (diametro / 2);
        int centroY1 = posY + (diametro / 2);

        // Calculamos el centro de la otra pelota
        int centroX2 = otra.posX + (otra.diametro / 2);
        int centroY2 = otra.posY + (otra.diametro / 2);

        // Calculamos las diferencias entre centros (distancia en X e Y)
        int diferenciaX = centroX1 - centroX2;
        int diferenciaY = centroY1 - centroY2;

        // Calculamos la suma de los radios
        int radioTotal = (diametro / 2) + (otra.diametro / 2);

        // Calculamos la distancia real al cuadrado
        int distanciaAlCuadrado = (diferenciaX * diferenciaX) + (diferenciaY * diferenciaY);

        // Comprobamos si están tocándose o superpuestas
        if (distanciaAlCuadrado <= (radioTotal * radioTotal)) {
            
            return true;  // Se tocan
            
        } else {
            
            return false; // No se tocan
            
        }
    }


    /**
    * Aumenta el diámetro de la pelota de la pelota.
    * Si tiene imagen, se redimensiona; si no, se agranda el texto del círculo.
    * @param aumento diámetro de la pelota
    */
    private void crecer(int aumento) {

        // Si el aumento no es positivo, no hacemos nada
        if (aumento <= 0) {
            
            return;
            
        }

        // Aumentamos el tamaño actual
        diametro = diametro + aumento;

        // Evitamos que el diámetro sea demasiado pequeño
        if (diametro < 10) {
            
            diametro = 10;
            
        }

        SwingUtilities.invokeLater(new Runnable() {
            
            @Override
            public void run() {

                // Ajustamos el tamaño y posición del JLabel
                etiqueta.setBounds(posX, posY, diametro, diametro);

                // Si NO tiene imagen, agrandamos el texto
                if (etiqueta.getIcon() == null) {
                    // Cambiamos el tamaño de la fuente
                    Font nuevaFuente = etiqueta.getFont().deriveFont(Font.BOLD, (float) diametro);
                    etiqueta.setFont(nuevaFuente);
                    
                } 
                // Si tiene imagen, la redimensionamos
                else {
                    
                    Icon iconoActual = etiqueta.getIcon();

                    if (iconoActual instanceof ImageIcon imageIcon) {
                        // Recuperamos la imagen original
                        Image imagen = imageIcon.getImage();

                        // Escalamos la imagen al nuevo tamaño
                        Image nuevaImagen = imagen.getScaledInstance(diametro, diametro, Image.SCALE_SMOOTH);

                        // Aplicamos la imagen reescalada
                        etiqueta.setIcon(new ImageIcon(nuevaImagen));
                        
                    }
                }
            }
        });
    }

    
}
