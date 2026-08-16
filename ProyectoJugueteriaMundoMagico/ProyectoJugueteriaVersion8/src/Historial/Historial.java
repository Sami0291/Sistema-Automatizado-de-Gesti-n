
package Historial;


import INICIO.Menu;
import INICIO.Login;
import INICIO.SesionUsuario;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;


public class Historial extends javax.swing.JFrame {
  
   DefaultTableModel modelo;
     private ListaEnlazadaHistorial lista = new ListaEnlazadaHistorial();
  
  
    public Historial() {
        initComponents();
        lblusuario.setText(SesionUsuario.usuario);
        txtfechaactual.setText(fecha());
        txthoraactual.setText(hora());
        
        modelo = new DefaultTableModel(
        new Object[]{"CLIENTE","TIPO DE MOVIMIENTO","FECHA","HORA","MOTIVO","CANTIDAD","PRODUCTO"},0
        );
        tblhistorial.setModel(modelo);
        
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        btncerrar = new javax.swing.JButton();
        btnvolver = new javax.swing.JButton();
        lblusuario = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblhistorial = new javax.swing.JTable();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        txtcliente = new javax.swing.JTextField();
        txtcantidad = new javax.swing.JTextField();
        cbxtipo = new javax.swing.JComboBox<>();
        cbxmotivo = new javax.swing.JComboBox<>();
        jLabel5 = new javax.swing.JLabel();
        txtfechaactual = new javax.swing.JLabel();
        txthoraactual = new javax.swing.JLabel();
        btnlimpiarhistorial = new javax.swing.JButton();
        txteliminarhistorial = new javax.swing.JButton();
        btnregistarhistorial = new javax.swing.JButton();
        btnmostrarhistorial = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        txtProducto = new javax.swing.JTextField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(204, 141, 179));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel4.setBackground(new java.awt.Color(125, 59, 83));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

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
        jPanel4.add(btncerrar, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 10, 170, 40));

        btnvolver.setBackground(new java.awt.Color(125, 59, 83));
        btnvolver.setFont(new java.awt.Font("Segoe UI Semibold", 1, 24)); // NOI18N
        btnvolver.setForeground(new java.awt.Color(156, 65, 98));
        btnvolver.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/menu.png"))); // NOI18N
        btnvolver.setBorder(null);
        btnvolver.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnvolverActionPerformed(evt);
            }
        });
        jPanel4.add(btnvolver, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 40, 40));

        lblusuario.setFont(new java.awt.Font("Cambria", 1, 18)); // NOI18N
        lblusuario.setForeground(new java.awt.Color(255, 255, 255));
        lblusuario.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/usuario.png"))); // NOI18N
        lblusuario.setText("Usuario");
        jPanel4.add(lblusuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 0, -1, 50));

        jPanel2.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 810, 60));

        jLabel1.setFont(new java.awt.Font("Cambria", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("TRASLADOS");
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 70, -1, -1));

        tblhistorial.setBackground(new java.awt.Color(240, 238, 238));
        tblhistorial.setFont(new java.awt.Font("Segoe UI Variable", 0, 15)); // NOI18N
        tblhistorial.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        tblhistorial.setAlignmentX(2.0F);
        tblhistorial.setAlignmentY(2.0F);
        tblhistorial.setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        tblhistorial.setDragEnabled(true);
        jScrollPane2.setViewportView(tblhistorial);

        jPanel2.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 430, 710, 300));

        jPanel1.setBackground(new java.awt.Color(204, 141, 179));
        jPanel1.setForeground(new java.awt.Color(232, 180, 22));
        jPanel1.setPreferredSize(new java.awt.Dimension(900, 700));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        jLabel2.setText("TIPO DE MOVIMIENTO   :");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 50, 170, 45));

        jLabel3.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        jLabel3.setText("HORA DE MOVIMIENTO   :");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 60, -1, 30));

        jLabel6.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        jLabel6.setText("FECHA DE MOVIMIENTO   :");
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 10, -1, 45));

        jLabel7.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        jLabel7.setText("MOTIVO   :");
        jPanel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 100, 80, 45));

        jLabel8.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        jLabel8.setText("CANTIDAD MOVIDA   :");
        jPanel1.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 150, 150, 45));

        txtcliente.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        txtcliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtclienteActionPerformed(evt);
            }
        });
        jPanel1.add(txtcliente, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 10, 200, 30));

        txtcantidad.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        txtcantidad.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtcantidadActionPerformed(evt);
            }
        });
        jPanel1.add(txtcantidad, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 160, 200, 30));

        cbxtipo.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        cbxtipo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "ENTRADA", "SALIDA", "VENTA", "DEVOLUCIÓN" }));
        jPanel1.add(cbxtipo, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 60, 200, 30));

        cbxmotivo.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        cbxmotivo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "REPOSICIÓN", "DEVOLUCIÓN", "AJUSTE", "OTRO" }));
        jPanel1.add(cbxmotivo, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 110, 200, 30));

        jLabel5.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        jLabel5.setText("CLIENTE   :");
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 0, -1, 45));

        txtfechaactual.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        txtfechaactual.setText("dd/MM/yyyy");
        jPanel1.add(txtfechaactual, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 30, -1, 10));

        txthoraactual.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        txthoraactual.setText("HH:mm:ss");
        jPanel1.add(txthoraactual, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 60, -1, 20));

        btnlimpiarhistorial.setBackground(new java.awt.Color(206, 240, 253));
        btnlimpiarhistorial.setFont(new java.awt.Font("Cambria", 1, 14)); // NOI18N
        btnlimpiarhistorial.setForeground(new java.awt.Color(51, 51, 51));
        btnlimpiarhistorial.setText("LIMPIAR");
        btnlimpiarhistorial.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnlimpiarhistorialActionPerformed(evt);
            }
        });
        jPanel1.add(btnlimpiarhistorial, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 250, 140, 30));

        txteliminarhistorial.setBackground(new java.awt.Color(206, 240, 253));
        txteliminarhistorial.setFont(new java.awt.Font("Cambria", 1, 14)); // NOI18N
        txteliminarhistorial.setForeground(new java.awt.Color(51, 51, 51));
        txteliminarhistorial.setText("ELIMINAR");
        txteliminarhistorial.setBorderPainted(false);
        txteliminarhistorial.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txteliminarhistorialActionPerformed(evt);
            }
        });
        jPanel1.add(txteliminarhistorial, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 250, 120, 30));

        btnregistarhistorial.setBackground(new java.awt.Color(206, 240, 253));
        btnregistarhistorial.setFont(new java.awt.Font("Cambria", 1, 14)); // NOI18N
        btnregistarhistorial.setForeground(new java.awt.Color(51, 51, 51));
        btnregistarhistorial.setText("REGISTRAR");
        btnregistarhistorial.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnregistarhistorialActionPerformed(evt);
            }
        });
        jPanel1.add(btnregistarhistorial, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 250, 140, 30));

        btnmostrarhistorial.setBackground(new java.awt.Color(206, 240, 253));
        btnmostrarhistorial.setFont(new java.awt.Font("Cambria", 1, 14)); // NOI18N
        btnmostrarhistorial.setForeground(new java.awt.Color(51, 51, 51));
        btnmostrarhistorial.setText("MOSTRAR");
        btnmostrarhistorial.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnmostrarhistorialActionPerformed(evt);
            }
        });
        jPanel1.add(btnmostrarhistorial, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 250, 140, 30));

        jLabel4.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        jLabel4.setText("PRODUCTO:");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(420, 110, -1, -1));
        jPanel1.add(txtProducto, new org.netbeans.lib.awtextra.AbsoluteConstraints(510, 100, 200, 30));

        jPanel2.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 130, 710, 300));

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 0, 810, 760));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    
    
    private void btnregistarhistorialActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnregistarhistorialActionPerformed
        try {
            ClaseHistorial obj = new ClaseHistorial(
                txtcliente.getText(),
                cbxtipo.getSelectedItem().toString(),
                txtfechaactual.getText(),
                txthoraactual.getText(),
                cbxmotivo.getSelectedItem().toString(),
                Integer.parseInt(txtcantidad.getText()),
                txtProducto.getText()   
            );

            lista.agregar(obj);
            JOptionPane.showMessageDialog(this, "Registro agregado.");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }//GEN-LAST:event_btnregistarhistorialActionPerformed

    private void btnmostrarhistorialActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnmostrarhistorialActionPerformed
        modelo.setRowCount(0);

        NodoHistorial aux = lista.inicio;
        while (aux != null) {
            ClaseHistorial x = aux.dato;
            modelo.addRow(new Object[]{
                x.getCliente(),
                x.getTipo(),
                x.getFecha(),
                x.getHora(),
                x.getMotivo(),
                x.getCantidad(),
                x.getProducto()  
            });
            aux = aux.siguiente;
        }
    }//GEN-LAST:event_btnmostrarhistorialActionPerformed

    private void txteliminarhistorialActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txteliminarhistorialActionPerformed
        int fila = tblhistorial.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione una fila para eliminar.");
            return;
        }
        modelo.removeRow(fila);  // elimina de la tabla visual
        lista.eliminar(fila);    // elimina de la lista enlazada
    }//GEN-LAST:event_txteliminarhistorialActionPerformed

    private void btnlimpiarhistorialActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnlimpiarhistorialActionPerformed
        txtcliente.setText("");
        txtcantidad.setText("");
        txtProducto.setText("");
        cbxtipo.setSelectedIndex(-1);
        cbxmotivo.setSelectedIndex(-1);
    }//GEN-LAST:event_btnlimpiarhistorialActionPerformed

    private void btncerrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btncerrarActionPerformed
        this.dispose();
        
        Login login = new Login();
        login.setVisible(true);
    }//GEN-LAST:event_btncerrarActionPerformed

    private void btnvolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnvolverActionPerformed
        Menu menu = new Menu();
        menu.setVisible(true);
        this.dispose();

    }//GEN-LAST:event_btnvolverActionPerformed

    private void txtcantidadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtcantidadActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtcantidadActionPerformed

    private void txtclienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtclienteActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtclienteActionPerformed

    public static String fecha (){
        Date fecha = new Date();
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
        return formato.format(fecha);
    }
    public static String hora (){
        Date hora = new Date();
        SimpleDateFormat formatoHora = new SimpleDateFormat("HH:mm:ss"); 
        return formatoHora.format(hora);

    }
    
   public static void main(String[] args) {
    java.awt.EventQueue.invokeLater(new Runnable() {
        public void run() {
            new Historial().setVisible(true);
        }
    });

    
}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btncerrar;
    private javax.swing.JButton btnlimpiarhistorial;
    private javax.swing.JButton btnmostrarhistorial;
    private javax.swing.JButton btnregistarhistorial;
    private javax.swing.JButton btnvolver;
    private javax.swing.JComboBox<String> cbxmotivo;
    private javax.swing.JComboBox<String> cbxtipo;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblusuario;
    private javax.swing.JTable tblhistorial;
    private javax.swing.JTextField txtProducto;
    private javax.swing.JTextField txtcantidad;
    private javax.swing.JTextField txtcliente;
    private javax.swing.JButton txteliminarhistorial;
    private javax.swing.JLabel txtfechaactual;
    private javax.swing.JLabel txthoraactual;
    // End of variables declaration//GEN-END:variables

}
    
