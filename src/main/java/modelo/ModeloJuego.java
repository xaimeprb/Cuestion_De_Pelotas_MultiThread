package modelo;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * Estado compartido entre hilos y la UI
 * Gestiona el área de juego, la lista de pelotas y la pausa global
 * @author Jaime Pérez Roget Blanco
 * @since 22/10/2025
 */
public class ModeloJuego {

    private final int anchoArena;
    private final int altoArena;

    private final Object bloqueoPausa = new Object();
    private boolean pausado = false;

    private final CopyOnWriteArrayList<Pelota> pelotas = new CopyOnWriteArrayList<>();
    // Ojo, muy guapo esto -> CopyOnWriteArrayList
    // Cada vez que hacemos una modificación nueva en la lista se hace una nueva copia
    // Del array interno, entonces esto facilita a no tener errores del tipo ConcurrentModificationException
    // De esta manera los lectores threads que leen y los escritores, threads que escriben, trabajan sobre una nueva copia sin bloquear a nadie

    public ModeloJuego(int anchoArena, int altoArena) {

        this.anchoArena = anchoArena;
        this.altoArena = altoArena;

    }
    
    public int getAnchoArena() {return this.anchoArena;}
    public int getAltoArena() {return this.altoArena;}
    public Object getBloqueoPausa() {return bloqueoPausa;}
    public boolean isPausado() {
    
        synchronized (bloqueoPausa) {
            
            return pausado;
            
        }
        
    }
    
    public boolean isPausadoDirecto() {return pausado;}
    
    /**
     * Cambia el estado de la pelota a pausado.
     * @param valor
     */
    public void setPausado(boolean valor) {
        
        synchronized (bloqueoPausa) {
                
            pausado = valor;
        
            if(!pausado) {

                bloqueoPausa.notifyAll(); // Despertamos a todos

            }
                
        }
        
    }
    
    public void waitMientrasPausado() throws InterruptedException {
        
        synchronized (bloqueoPausa) {
            
            while (pausado) {          // leemos el flag DENTRO del mismo 
                
                bloqueoPausa.wait();   // y esperamos aquí
                
            }
        }
    }
    
    public List<Pelota> getPelotas() { return pelotas; }
    public void anadirPelota(Pelota p) { pelotas.add(p); }
    public void eliminarPelota(Pelota p) { pelotas.remove(p);
    
    }
    
}
