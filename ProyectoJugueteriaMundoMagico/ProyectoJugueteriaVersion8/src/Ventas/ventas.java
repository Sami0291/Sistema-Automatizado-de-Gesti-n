package Ventas;


import INICIO.Menu;
import INICIO.Login;
import INICIO.SesionUsuario;


import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class ventas extends javax.swing.JFrame {
    DefaultTableModel modelo;
    ListaEnlazadaVenta lista = new ListaEnlazadaVenta();
       
   
public ventas() {
        initComponents();
        setLocationRelativeTo(null);
        txtfechaactual.setText(fecha());
        txthoraactual.setText(hora());
        
        modelo = new DefaultTableModel(
        new Object[]{"CLIENTE", "DNI", "FECHA", "HORA","PRODUCTO",
                     "CAJERO", "TIPO", "MÉTODO DE PAGO","CANTIDAD","PRECIO","TOTAL"}, 0
    );

        tblventas.setModel(modelo);
        lblusuario.setText(SesionUsuario.usuario);  
        
}

 
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        btncerrar = new javax.swing.JButton();
        btnvolver = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        btnregistrarventas = new javax.swing.JButton();
        btnmostrarventas = new javax.swing.JButton();
        btnlimpiarventas = new javax.swing.JButton();
        txteliminarventas = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        txthoraactual = new javax.swing.JLabel();
        txtdni = new javax.swing.JTextField();
        txtfechaactual = new javax.swing.JLabel();
        cmbtipoproducto = new javax.swing.JComboBox<>();
        jLabel9 = new javax.swing.JLabel();
        txtcantidad = new javax.swing.JTextField();
        cmbmetodopago = new javax.swing.JComboBox<>();
        jLabel10 = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        txtcliente = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        txtprecio = new javax.swing.JTextField();
        jLabel14 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        lblusuario = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        txtProducto = new javax.swing.JTextField();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblventas = new javax.swing.JTable();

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
        jPanel4.add(btncerrar, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 10, 150, 40));

        btnvolver.setBackground(new java.awt.Color(125, 59, 83));
        btnvolver.setFont(new java.awt.Font("Cambria", 1, 14)); // NOI18N
        btnvolver.setForeground(new java.awt.Color(156, 65, 98));
        btnvolver.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/menu.png"))); // NOI18N
        btnvolver.setBorder(null);
        btnvolver.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnvolverActionPerformed(evt);
            }
        });
        jPanel4.add(btnvolver, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 50, -1));

        jLabel1.setFont(new java.awt.Font("Cambria", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/usuario.png"))); // NOI18N
        jLabel1.setText("Usuario");
        jPanel4.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 0, -1, -1));

        jPanel2.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 890, 60));

        jLabel7.setFont(new java.awt.Font("Cambria", 1, 36)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("GESTIÓN DE VENTAS");
        jPanel2.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 70, -1, -1));

        btnregistrarventas.setBackground(new java.awt.Color(206, 240, 253));
        btnregistrarventas.setFont(new java.awt.Font("Cambria", 1, 14)); // NOI18N
        btnregistrarventas.setForeground(new java.awt.Color(51, 51, 51));
        btnregistrarventas.setText("REGISTRAR");
        btnregistrarventas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnregistrarventasActionPerformed(evt);
            }
        });
        jPanel2.add(btnregistrarventas, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 390, 140, 30));

        btnmostrarventas.setBackground(new java.awt.Color(206, 240, 253));
        btnmostrarventas.setFont(new java.awt.Font("Cambria", 1, 14)); // NOI18N
        btnmostrarventas.setForeground(new java.awt.Color(51, 51, 51));
        btnmostrarventas.setText("MOSTRAR");
        btnmostrarventas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnmostrarventasActionPerformed(evt);
            }
        });
        jPanel2.add(btnmostrarventas, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 390, 140, 30));

        btnlimpiarventas.setBackground(new java.awt.Color(206, 240, 253));
        btnlimpiarventas.setFont(new java.awt.Font("Cambria", 1, 14)); // NOI18N
        btnlimpiarventas.setForeground(new java.awt.Color(51, 51, 51));
        btnlimpiarventas.setText("LIMPIAR");
        btnlimpiarventas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnlimpiarventasActionPerformed(evt);
            }
        });
        jPanel2.add(btnlimpiarventas, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 390, 140, 30));

        txteliminarventas.setBackground(new java.awt.Color(206, 240, 253));
        txteliminarventas.setFont(new java.awt.Font("Cambria", 1, 14)); // NOI18N
        txteliminarventas.setForeground(new java.awt.Color(51, 51, 51));
        txteliminarventas.setText("ELIMINAR");
        txteliminarventas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txteliminarventasActionPerformed(evt);
            }
        });
        jPanel2.add(txteliminarventas, new org.netbeans.lib.awtextra.AbsoluteConstraints(610, 390, 140, 30));

        jPanel1.setBackground(new java.awt.Color(204, 141, 179));
        jPanel1.setForeground(new java.awt.Color(232, 180, 22));
        jPanel1.setLayout(null);

        jLabel4.setFont(new java.awt.Font("Cambria", 1, 14)); // NOI18N
        jLabel4.setText("CANTIDAD   :");
        jPanel1.add(jLabel4);
        jLabel4.setBounds(450, 150, 90, 40);

        jLabel2.setFont(new java.awt.Font("Cambria", 1, 14)); // NOI18N
        jLabel2.setText("CAJERO   :");
        jPanel1.add(jLabel2);
        jLabel2.setBounds(20, 170, 120, 40);

        jLabel3.setFont(new java.awt.Font("Cambria", 1, 14)); // NOI18N
        jLabel3.setText("DNI   :");
        jPanel1.add(jLabel3);
        jLabel3.setBounds(40, 40, 50, 40);

        txthoraactual.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        txthoraactual.setText("HH:mm:ss");
        jPanel1.add(txthoraactual);
        txthoraactual.setBounds(100, 130, 150, 40);

        txtdni.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        txtdni.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtdniActionPerformed(evt);
            }
        });
        jPanel1.add(txtdni);
        txtdni.setBounds(100, 50, 240, 30);

        txtfechaactual.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        txtfechaactual.setText("dd/MM/yyyy");
        jPanel1.add(txtfechaactual);
        txtfechaactual.setBounds(100, 90, 100, 40);

        cmbtipoproducto.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        cmbtipoproducto.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "NIÑOS", "NIÑAS", "BEBES" }));
        jPanel1.add(cmbtipoproducto);
        cmbtipoproducto.setBounds(550, 60, 280, 30);

        jLabel9.setFont(new java.awt.Font("Cambria", 1, 14)); // NOI18N
        jLabel9.setText("CLIENTE   :");
        jPanel1.add(jLabel9);
        jLabel9.setBounds(10, 0, 118, 40);

        txtcantidad.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        txtcantidad.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtcantidadActionPerformed(evt);
            }
        });
        jPanel1.add(txtcantidad);
        txtcantidad.setBounds(550, 160, 280, 30);

        cmbmetodopago.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        cmbmetodopago.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "TARJETA", "YAPE / PLIN", "EFECTIVO" }));
        jPanel1.add(cmbmetodopago);
        cmbmetodopago.setBounds(550, 10, 280, 30);

        jLabel10.setFont(new java.awt.Font("Cambria", 1, 14)); // NOI18N
        jLabel10.setText("MÉTODO DE PAGO   :");
        jPanel1.add(jLabel10);
        jLabel10.setBounds(400, 0, 150, 40);

        jLabel11.setFont(new java.awt.Font("Cambria", 1, 14)); // NOI18N
        jLabel11.setText("TIPO DE PRODUCTO   :");
        jPanel1.add(jLabel11);
        jLabel11.setBounds(390, 50, 160, 40);

        txtcliente.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        txtcliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtclienteActionPerformed(evt);
            }
        });
        jPanel1.add(txtcliente);
        txtcliente.setBounds(100, 10, 240, 30);

        jLabel12.setFont(new java.awt.Font("Cambria", 1, 14)); // NOI18N
        jLabel12.setText("PRECIO   :");
        jPanel1.add(jLabel12);
        jLabel12.setBounds(470, 100, 70, 40);

        txtprecio.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        txtprecio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtprecioActionPerformed(evt);
            }
        });
        jPanel1.add(txtprecio);
        txtprecio.setBounds(550, 110, 280, 30);

        jLabel14.setFont(new java.awt.Font("Cambria", 1, 14)); // NOI18N
        jLabel14.setText("FECHA  :");
        jPanel1.add(jLabel14);
        jLabel14.setBounds(30, 90, 60, 40);

        jLabel8.setFont(new java.awt.Font("Cambria", 1, 14)); // NOI18N
        jLabel8.setText("HORA   :");
        jPanel1.add(jLabel8);
        jLabel8.setBounds(30, 130, 60, 40);

        lblusuario.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        lblusuario.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        lblusuario.setText("USUARIO");
        jPanel1.add(lblusuario);
        lblusuario.setBounds(100, 170, 110, 40);

        jLabel5.setFont(new java.awt.Font("Cambria", 1, 14)); // NOI18N
        jLabel5.setText("PRODUCTO:");
        jPanel1.add(jLabel5);
        jLabel5.setBounds(450, 220, 90, 18);

        txtProducto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtProductoActionPerformed(evt);
            }
        });
        jPanel1.add(txtProducto);
        txtProducto.setBounds(550, 210, 280, 30);

        jPanel2.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 120, 860, 260));

        tblventas.setBackground(new java.awt.Color(240, 238, 238));
        tblventas.setFont(new java.awt.Font("Segoe UI Semibold", 0, 15)); // NOI18N
        tblventas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        tblventas.setAlignmentX(5.0F);
        tblventas.setAlignmentY(5.0F);
        tblventas.setEditingColumn(3);
        tblventas.setEditingRow(3);
        jScrollPane2.setViewportView(tblventas);

        jPanel2.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 440, 860, 240));

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 900, 710));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtprecioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtprecioActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtprecioActionPerformed

    private void txtclienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtclienteActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtclienteActionPerformed

    private void txtcantidadActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtcantidadActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtcantidadActionPerformed

    private void txtdniActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtdniActionPerformed

    }//GEN-LAST:event_txtdniActionPerformed

    private void txteliminarventasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txteliminarventasActionPerformed
        int fila = tblventas.getSelectedRow();
        if (fila == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Seleccione una fila para eliminar.");
            return;
        }
        DefaultTableModel modelo = (DefaultTableModel) tblventas.getModel();
        modelo.removeRow(fila);
    }//GEN-LAST:event_txteliminarventasActionPerformed

    private void btnlimpiarventasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnlimpiarventasActionPerformed
        txtcliente.setText("");
        txtdni.setText("");
        txtProducto.setText("");
        cmbmetodopago.setSelectedIndex(-1);
        cmbtipoproducto.setSelectedIndex(-1);
        txtprecio.setText("");
        txtcantidad.setText("");
    }//GEN-LAST:event_btnlimpiarventasActionPerformed

    private void btnmostrarventasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnmostrarventasActionPerformed
        DefaultTableModel modelo = (DefaultTableModel) tblventas.getModel();
        modelo.setRowCount(0);

        NodoVenta aux = lista.inicio;
        while(aux != null) {
            ClaseVenta x = aux.dato;
            modelo.addRow(new Object[]{
                x.getCliente(),
                x.getDni(),
                x.getFecha(),
                x.getHora(),
                x.getProducto(),      
                x.getCajero(),
                x.getTipoProducto(),  
                x.getMetodoPago(),    
                x.getCantidad(),
                x.getPrecio(),
                x.getTotal()
            });
            aux = aux.siguiente;
        }
    }//GEN-LAST:event_btnmostrarventasActionPerformed

    private void btnregistrarventasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnregistrarventasActionPerformed
        try {
            // Validamos DNI
            String dni = txtdni.getText().trim();
            if(!dni.matches("\\d{8}")) {
                JOptionPane.showMessageDialog(this, "El DNI debe tener 8 números");
                return;
            }

            // Fecha y hora reales
            java.time.LocalDateTime now = java.time.LocalDateTime.now();
            String fecha = now.toLocalDate().toString();
            String hora = now.toLocalTime().withNano(0).toString();

            int cantidad = Integer.parseInt(txtcantidad.getText());
            double precio = Double.parseDouble(txtprecio.getText());

            ClaseVenta v;
            v = new ClaseVenta(
                txtcliente.getText(),
                txtdni.getText(),
                txtfechaactual.getText(),
                txthoraactual.getText(),
                lblusuario.getText(),
                txtProducto.getText(),                          
                cmbtipoproducto.getSelectedItem().toString(),   
                cmbmetodopago.getSelectedItem().toString(),     
                Integer.parseInt(txtcantidad.getText()),
                Double.parseDouble(txtprecio.getText())
            );

            lista.agregar(v);

            JOptionPane.showMessageDialog(this, "Venta registrada correctamente");

            btnlimpiarventasActionPerformed(null);
        } catch(Exception e) {
            JOptionPane.showMessageDialog(this, "Este campo solo acepta numero, favor de escribir un numero /nError: " + e.getMessage());
        }

    }//GEN-LAST:event_btnregistrarventasActionPerformed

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

    private void txtProductoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtProductoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtProductoActionPerformed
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
            new ventas().setVisible(true);
        }
    });
}   
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btncerrar;
    private javax.swing.JButton btnlimpiarventas;
    private javax.swing.JButton btnmostrarventas;
    private javax.swing.JButton btnregistrarventas;
    private javax.swing.JButton btnvolver;
    private javax.swing.JComboBox<String> cmbmetodopago;
    private javax.swing.JComboBox<String> cmbtipoproducto;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblusuario;
    private javax.swing.JTable tblventas;
    private javax.swing.JTextField txtProducto;
    private javax.swing.JTextField txtcantidad;
    private javax.swing.JTextField txtcliente;
    private javax.swing.JTextField txtdni;
    private javax.swing.JButton txteliminarventas;
    private javax.swing.JLabel txtfechaactual;
    private javax.swing.JLabel txthoraactual;
    private javax.swing.JTextField txtprecio;
    // End of variables declaration//GEN-END:variables

}