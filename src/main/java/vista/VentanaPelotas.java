package vista;

import controlador.ControladorPelotas;
import java.awt.Color;
import java.awt.Dimension;
import javax.swing.JButton;
import javax.swing.JPanel;
import modelo.ModeloJuego;

/**
 * Ventana principal del juego
 * @author Jaime Pérez Roget Blanco
 * @since 22/10/2025
 */
public class VentanaPelotas extends javax.swing.JFrame {
    
    private ModeloJuego modelo;
    private ControladorPelotas controlador;

    public VentanaPelotas() {
        
        initComponents();
        jPanel1.setLayout(null);
        jPanel1.setPreferredSize(new Dimension(700, 400));
        jPanel1.setFocusable(true);
        jPanel1.requestFocusInWindow();
        jPanel1.setBackground(new Color(230,245,255));
       
    }
    
    /**
     * Permite inyectar el modelo y el controlador desde el main sin romper el Form Editor.
     * @param modelo
     * @param controlador
     */
    public void setModeloYControlador(ModeloJuego modelo, ControladorPelotas controlador) {
        
        this.modelo = modelo;
        this.controlador = controlador;
        // Conectar teclado a la arena (el controlador añade el KeyListener)
        this.controlador.conectarTeclado(jPanel1);
    }
    
    /**
     * Exponemos la arena para leer tamaño y para que el controlador pueda añadir pelotas.
     */
    public JPanel getArena() {return jPanel1;}
    
    public void devolverFocoArena() { jPanel1.requestFocusInWindow();}

    public JButton getBtnAnadir(){return btnAnadir;}
    public JButton getBtnDepredadora(){return btnDepredadora;}
    public JButton getBtnImagen(){return btnImagen;}
    public JButton getBtnPausar(){return btnPausar;}

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        btnAnadir = new javax.swing.JButton();
        btnPausar = new javax.swing.JButton();
        btnDepredadora = new javax.swing.JButton();
        btnImagen = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Pelotillas Game");
        setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        setResizable(false);

        jPanel1.setBorder(new javax.swing.border.MatteBorder(null));

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 696, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 401, Short.MAX_VALUE)
        );

        btnAnadir.setText("AÑADIR");
        btnAnadir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAnadirActionPerformed(evt);
            }
        });

        btnPausar.setText("PAUSAR");
        btnPausar.setToolTipText("");
        btnPausar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPausarActionPerformed(evt);
            }
        });

        btnDepredadora.setText("DEPREDADORA");
        btnDepredadora.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDepredadoraActionPerformed(evt);
            }
        });

        btnImagen.setText("IMAGEN");
        btnImagen.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnImagenActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(34, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGap(63, 63, 63)
                .addComponent(btnAnadir)
                .addGap(97, 97, 97)
                .addComponent(btnPausar)
                .addGap(79, 79, 79)
                .addComponent(btnDepredadora)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnImagen)
                .addGap(93, 93, 93))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 98, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAnadir)
                    .addComponent(btnPausar)
                    .addComponent(btnDepredadora)
                    .addComponent(btnImagen))
                .addGap(43, 43, 43))
        );

        getAccessibleContext().setAccessibleDescription("");

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnAnadirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAnadirActionPerformed
        
        if (controlador != null) { 
            
            controlador.crearPelotaAleatoria(false, null);
        
        }
        
    }//GEN-LAST:event_btnAnadirActionPerformed

    private void btnPausarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPausarActionPerformed
    
        // Ya está en el ControladorPelotas
        
    }//GEN-LAST:event_btnPausarActionPerformed

    private void btnImagenActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnImagenActionPerformed
        
        if (controlador != null) {
            
            controlador.crearPelotaConImagen(this);
        
        }
        
    }//GEN-LAST:event_btnImagenActionPerformed

    private void btnDepredadoraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDepredadoraActionPerformed
        
        if (controlador != null) {
            
            controlador.crearPelotaAleatoria(true, null);
        
        }
        
    }//GEN-LAST:event_btnDepredadoraActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
       
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(VentanaPelotas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(VentanaPelotas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(VentanaPelotas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(VentanaPelotas.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                
                VentanaPelotas ventanaPelotas = new VentanaPelotas();
                ventanaPelotas.setVisible(true);
                
                Dimension dimension = ventanaPelotas.getArena().getSize();
                
                ModeloJuego modelo = new ModeloJuego(dimension.width, dimension.height);
                ControladorPelotas controlador = new ControladorPelotas(modelo, ventanaPelotas);
                ventanaPelotas.setModeloYControlador(modelo, controlador);                

                controlador.inicializar();
                
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAnadir;
    private javax.swing.JButton btnDepredadora;
    private javax.swing.JButton btnImagen;
    private javax.swing.JButton btnPausar;
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}
