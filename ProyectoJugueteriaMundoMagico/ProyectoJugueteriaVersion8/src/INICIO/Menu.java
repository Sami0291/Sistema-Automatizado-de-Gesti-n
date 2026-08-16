
package INICIO;

import Inventario.Inventario;
import Historial.Historial;
import GestionDeProductos.Productos;
import Ventas.ventas;
import Usuario.Usuario;


public class Menu extends javax.swing.JFrame {

    public Menu() {
        initComponents();

        
        lblusuario.setText(SesionUsuario.usuario);

        
        btnUsuarios.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUsuariosActionPerformed(evt);
            }
        });

        
        if ("Administrador".equals(SesionUsuario.cargo)) {
            btnUsuarios.setVisible(true);
        } else {
            btnUsuarios.setVisible(false);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jSpinner1 = new javax.swing.JSpinner();
        jRadioButton1 = new javax.swing.JRadioButton();
        btnventasinicio = new javax.swing.JButton();
        btnhistorialinicio = new javax.swing.JButton();
        btninventarioinicio = new javax.swing.JButton();
        btnUsuarios = new javax.swing.JButton();
        btnproductosInicio = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        lblusuario = new javax.swing.JLabel();
        btncerrar = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();

        jRadioButton1.setText("jRadioButton1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMaximumSize(new java.awt.Dimension(820, 495));
        setMinimumSize(new java.awt.Dimension(820, 495));
        setPreferredSize(new java.awt.Dimension(820, 495));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnventasinicio.setBackground(new java.awt.Color(206, 240, 253));
        btnventasinicio.setFont(new java.awt.Font("Cambria", 1, 24)); // NOI18N
        btnventasinicio.setForeground(new java.awt.Color(51, 51, 51));
        btnventasinicio.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/punto-de-venta.png"))); // NOI18N
        btnventasinicio.setText("Ventas");
        btnventasinicio.setBorder(null);
        btnventasinicio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnventasinicioActionPerformed(evt);
            }
        });
        getContentPane().add(btnventasinicio, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 140, 230, 60));

        btnhistorialinicio.setBackground(new java.awt.Color(206, 240, 253));
        btnhistorialinicio.setFont(new java.awt.Font("Cambria", 1, 24)); // NOI18N
        btnhistorialinicio.setForeground(new java.awt.Color(51, 51, 51));
        btnhistorialinicio.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/tiempo.png"))); // NOI18N
        btnhistorialinicio.setText("Historial");
        btnhistorialinicio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnhistorialinicioActionPerformed(evt);
            }
        });
        getContentPane().add(btnhistorialinicio, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 240, 230, 60));

        btninventarioinicio.setBackground(new java.awt.Color(206, 240, 253));
        btninventarioinicio.setFont(new java.awt.Font("Cambria", 1, 24)); // NOI18N
        btninventarioinicio.setForeground(new java.awt.Color(51, 51, 51));
        btninventarioinicio.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/gestion-de-materiales.png"))); // NOI18N
        btninventarioinicio.setText("Inventario");
        btninventarioinicio.setBorder(null);
        btninventarioinicio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btninventarioinicioActionPerformed(evt);
            }
        });
        getContentPane().add(btninventarioinicio, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 140, 240, 60));

        btnUsuarios.setBackground(new java.awt.Color(206, 240, 253));
        btnUsuarios.setFont(new java.awt.Font("Cambria", 1, 24)); // NOI18N
        btnUsuarios.setForeground(new java.awt.Color(51, 51, 51));
        btnUsuarios.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/tecnicos.png"))); // NOI18N
        btnUsuarios.setText("Usuarios");
        btnUsuarios.setBorder(null);
        getContentPane().add(btnUsuarios, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 340, 230, 60));

        btnproductosInicio.setBackground(new java.awt.Color(206, 240, 253));
        btnproductosInicio.setFont(new java.awt.Font("Cambria", 1, 24)); // NOI18N
        btnproductosInicio.setForeground(new java.awt.Color(51, 51, 51));
        btnproductosInicio.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/producto.png"))); // NOI18N
        btnproductosInicio.setText("Producto");
        btnproductosInicio.setBorder(null);
        btnproductosInicio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnproductosInicioActionPerformed(evt);
            }
        });
        getContentPane().add(btnproductosInicio, new org.netbeans.lib.awtextra.AbsoluteConstraints(360, 240, 240, -1));

        jLabel3.setFont(new java.awt.Font("Cambria", 1, 36)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("¡Bienvenido al Menu de opciones!");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 80, -1, -1));

        jPanel1.setBackground(new java.awt.Color(125, 59, 83));

        lblusuario.setFont(new java.awt.Font("Cambria", 1, 18)); // NOI18N
        lblusuario.setForeground(new java.awt.Color(255, 255, 255));
        lblusuario.setText("Usuario");
        lblusuario.setVerticalAlignment(javax.swing.SwingConstants.TOP);

        btncerrar.setBackground(new java.awt.Color(125, 59, 83));
        btncerrar.setFont(new java.awt.Font("Cambria", 1, 14)); // NOI18N
        btncerrar.setForeground(new java.awt.Color(239, 153, 182));
        btncerrar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/cerrar-sesion.png"))); // NOI18N
        btncerrar.setText("CERRAR SESIÓN");
        btncerrar.setBorder(null);
        btncerrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btncerrarActionPerformed(evt);
            }
        });

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/usuario.png"))); // NOI18N

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(lblusuario)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 473, Short.MAX_VALUE)
                .addComponent(btncerrar, javax.swing.GroupLayout.PREFERRED_SIZE, 178, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(38, 38, 38))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jLabel1)
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(17, 17, 17)
                        .addComponent(lblusuario))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addComponent(btncerrar)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 10, 840, 50));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/fondos/Menu principal.jpeg"))); // NOI18N
        jLabel2.setMaximumSize(new java.awt.Dimension(920, 980));
        jLabel2.setMinimumSize(new java.awt.Dimension(920, 980));
        jLabel2.setPreferredSize(new java.awt.Dimension(980, 980));
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(-150, 10, 990, 500));

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    
    private void btnventasinicioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnventasinicioActionPerformed
        ventas ventanaVentas = new ventas();
        ventanaVentas.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnventasinicioActionPerformed

    
    private void btnhistorialinicioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnhistorialinicioActionPerformed
        Historial ventanaHistorial = new Historial();
        ventanaHistorial.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnhistorialinicioActionPerformed

    
    private void btninventarioinicioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btninventarioinicioActionPerformed
        Inventario ventanaInventario = new Inventario();
        ventanaInventario.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btninventarioinicioActionPerformed

    
    private void btnproductosInicioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnproductosInicioActionPerformed
        Productos ventanaProducto = new Productos();
        ventanaProducto.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnproductosInicioActionPerformed

    // Botón Usuarios
    private void btnUsuariosActionPerformed(java.awt.event.ActionEvent evt) {
        Usuario ventanaUsuario = new Usuario();
        ventanaUsuario.setVisible(true);
        this.dispose();
    }

    
    private void btncerrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btncerrarActionPerformed
        Login login = new Login();
        login.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btncerrarActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Menu().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnUsuarios;
    private javax.swing.JButton btncerrar;
    private javax.swing.JButton btnhistorialinicio;
    private javax.swing.JButton btninventarioinicio;
    private javax.swing.JButton btnproductosInicio;
    private javax.swing.JButton btnventasinicio;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JRadioButton jRadioButton1;
    private javax.swing.JSpinner jSpinner1;
    private javax.swing.JLabel lblusuario;
    // End of variables declaration//GEN-END:variables
}
