
package GestionDeProductos;


import INICIO.Menu;
import INICIO.Login;
import INICIO.SesionUsuario;

import javax.swing.table.DefaultTableModel;


public class Productos extends javax.swing.JFrame {
    private ListaEnlazadaProducto lista = new ListaEnlazadaProducto();
    private DefaultTableModel tblModel;
    private final String [] header = {"NOMBRE DEL PRODUCTO","EDAD","MATERIAL","GARANTÍA","ORIGEN"};
  
    public Productos() {
        initComponents();
        tblModel = new DefaultTableModel(null, header);
        tblproducto.setModel(tblModel);
        
        lblusuario.setText(SesionUsuario.usuario);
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
        jPanel1 = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        txtnombre = new javax.swing.JTextField();
        cbxpais = new javax.swing.JComboBox<>();
        cbxmaterial = new javax.swing.JComboBox<>();
        jLabel10 = new javax.swing.JLabel();
        cbxedad1 = new javax.swing.JComboBox<>();
        cbxgarantía = new javax.swing.JComboBox<>();
        btnagregarproducto = new javax.swing.JButton();
        btnmostrarproducto = new javax.swing.JButton();
        btneliminarproducto = new javax.swing.JButton();
        btnlimpiarproducto = new javax.swing.JButton();
        btnbuscarproducto = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblproducto = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(204, 141, 179));
        jPanel2.setMaximumSize(new java.awt.Dimension(810, 580));
        jPanel2.setMinimumSize(new java.awt.Dimension(810, 580));
        jPanel2.setPreferredSize(new java.awt.Dimension(810, 580));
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
        jPanel4.add(btncerrar, new org.netbeans.lib.awtextra.AbsoluteConstraints(650, 10, 180, 30));

        btnvolver.setBackground(new java.awt.Color(125, 59, 83));
        btnvolver.setFont(new java.awt.Font("Cambria", 1, 14)); // NOI18N
        btnvolver.setForeground(new java.awt.Color(239, 153, 182));
        btnvolver.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/menu.png"))); // NOI18N
        btnvolver.setBorder(null);
        btnvolver.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnvolverActionPerformed(evt);
            }
        });
        jPanel4.add(btnvolver, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 10, 50, 30));

        lblusuario.setFont(new java.awt.Font("Cambria", 1, 18)); // NOI18N
        lblusuario.setForeground(new java.awt.Color(255, 255, 255));
        lblusuario.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/usuario.png"))); // NOI18N
        lblusuario.setText(" Usuario");
        jPanel4.add(lblusuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 0, -1, -1));

        jPanel2.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 40, 840, 60));

        jLabel1.setFont(new java.awt.Font("Cambria", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("GESTIÓN DE PRODUCTOS");
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(160, 110, -1, -1));

        jPanel1.setBackground(new java.awt.Color(204, 141, 179));
        jPanel1.setForeground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel4.setFont(new java.awt.Font("Cambria", 1, 14)); // NOI18N
        jLabel4.setText("NOMBRE DEL PRODUCTO   :");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 10, -1, 45));

        jLabel2.setFont(new java.awt.Font("Cambria", 1, 14)); // NOI18N
        jLabel2.setText("MATERIAL   :");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 120, -1, 45));

        jLabel3.setFont(new java.awt.Font("Cambria", 1, 14)); // NOI18N
        jLabel3.setText("EDAD RECOMENDADA   :");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 60, -1, 45));

        jLabel7.setFont(new java.awt.Font("Cambria", 1, 14)); // NOI18N
        jLabel7.setText("PAÍS DE ORIGEN   :");
        jPanel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 240, 130, 45));

        txtnombre.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        txtnombre.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtnombreActionPerformed(evt);
            }
        });
        jPanel1.add(txtnombre, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 10, 220, 30));

        cbxpais.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        cbxpais.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "CHINA", "PERÚ ", "JAPÓN" }));
        jPanel1.add(cbxpais, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 240, 220, 40));

        cbxmaterial.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        cbxmaterial.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "NATURAL", "SINTÉTICOS", "METAL", "TEXTIL", "INDUSTRIAL", "RECICLADO", "IMPRESIÓN 3D" }));
        jPanel1.add(cbxmaterial, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 120, 220, 40));

        jLabel10.setFont(new java.awt.Font("Cambria", 1, 14)); // NOI18N
        jLabel10.setText("GARANTÍA   :");
        jPanel1.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 180, 90, 45));

        cbxedad1.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        cbxedad1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "BEBES", "+3", "+5", "+10", "+15" }));
        jPanel1.add(cbxedad1, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 60, 220, 40));

        cbxgarantía.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        cbxgarantía.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "1 AÑO", "1 MES", "1 SEMANA" }));
        jPanel1.add(cbxgarantía, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 180, 220, 40));

        btnagregarproducto.setBackground(new java.awt.Color(206, 240, 253));
        btnagregarproducto.setFont(new java.awt.Font("Cambria", 1, 14)); // NOI18N
        btnagregarproducto.setForeground(new java.awt.Color(51, 51, 51));
        btnagregarproducto.setText("AGREGAR");
        btnagregarproducto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnagregarproductoActionPerformed(evt);
            }
        });
        jPanel1.add(btnagregarproducto, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 300, 130, 30));

        btnmostrarproducto.setBackground(new java.awt.Color(206, 240, 253));
        btnmostrarproducto.setFont(new java.awt.Font("Cambria", 1, 14)); // NOI18N
        btnmostrarproducto.setForeground(new java.awt.Color(51, 51, 51));
        btnmostrarproducto.setText("MOSTRAR");
        btnmostrarproducto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnmostrarproductoActionPerformed(evt);
            }
        });
        jPanel1.add(btnmostrarproducto, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 300, 130, 30));

        btneliminarproducto.setBackground(new java.awt.Color(206, 240, 253));
        btneliminarproducto.setFont(new java.awt.Font("Cambria", 1, 14)); // NOI18N
        btneliminarproducto.setForeground(new java.awt.Color(51, 51, 51));
        btneliminarproducto.setText("ELIMINAR");
        btneliminarproducto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btneliminarproductoActionPerformed(evt);
            }
        });
        jPanel1.add(btneliminarproducto, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 300, 130, 30));

        btnlimpiarproducto.setBackground(new java.awt.Color(206, 240, 253));
        btnlimpiarproducto.setFont(new java.awt.Font("Cambria", 1, 14)); // NOI18N
        btnlimpiarproducto.setForeground(new java.awt.Color(51, 51, 51));
        btnlimpiarproducto.setText("LIMPIAR");
        btnlimpiarproducto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnlimpiarproductoActionPerformed(evt);
            }
        });
        jPanel1.add(btnlimpiarproducto, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 300, 130, 30));

        btnbuscarproducto.setBackground(new java.awt.Color(206, 240, 253));
        btnbuscarproducto.setFont(new java.awt.Font("Cambria", 1, 14)); // NOI18N
        btnbuscarproducto.setForeground(new java.awt.Color(51, 51, 51));
        btnbuscarproducto.setText("BUSCAR");
        btnbuscarproducto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnbuscarproductoActionPerformed(evt);
            }
        });
        jPanel1.add(btnbuscarproducto, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 10, 130, 30));

        jPanel2.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 170, 750, 330));

        tblproducto.setBackground(new java.awt.Color(240, 238, 238));
        tblproducto.setFont(new java.awt.Font("Segoe UI Variable", 0, 15)); // NOI18N
        tblproducto.setAlignmentX(2.0F);
        tblproducto.setAlignmentY(2.0F);
        jScrollPane2.setViewportView(tblproducto);

        jPanel2.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(50, 510, 750, 270));

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, -40, 840, 810));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtnombreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtnombreActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtnombreActionPerformed

    private void btnagregarproductoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnagregarproductoActionPerformed
    String nombre = txtnombre.getText();
    String edad = cbxedad1.getSelectedItem().toString();
    String material = cbxmaterial.getSelectedItem().toString();
    String garantia = cbxgarantía.getSelectedItem().toString();
    String pais = cbxpais.getSelectedItem().toString();

    if(nombre.isEmpty() || edad.equals("SELECCIONAR") || material.equals("SELECCIONAR")) {
        javax.swing.JOptionPane.showMessageDialog(this, "Completa todos los campos correctamente.");
        return;
    }

    ClaseProducto p = new ClaseProducto(nombre, edad, material, garantia, pais);
    lista.agregarProducto(p);
    javax.swing.JOptionPane.showMessageDialog(this, "Producto agregado correctamente.");
    limpiarCampos();
    }//GEN-LAST:event_btnagregarproductoActionPerformed

    private void btnlimpiarproductoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnlimpiarproductoActionPerformed

        txtnombre.setText("");
        cbxedad1.setSelectedIndex(-1);
        cbxmaterial.setSelectedIndex(-1);
        cbxgarantía.setSelectedIndex(-1);
        cbxpais.setSelectedIndex(-1);
    }//GEN-LAST:event_btnlimpiarproductoActionPerformed

    private void btnbuscarproductoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnbuscarproductoActionPerformed
      String nombreBuscado = txtnombre.getText().trim();

    if (nombreBuscado.isEmpty()) {
        javax.swing.JOptionPane.showMessageDialog(this, "Ingrese el nombre del producto a buscar.");
        return;
    }

    tblModel.setRowCount(0); // limpiar tabla antes de mostrar el resultado

    NodoProducto aux = lista.inicio;
    boolean encontrado = false;

    while (aux != null) {
        ClaseProducto p = aux.dato;

        if (p.getNombre().equalsIgnoreCase(nombreBuscado)) {
            tblModel.addRow(new Object[]{
                p.getNombre(),
                p.getEdad(),
                p.getMaterial(),
                p.getGarantia(),
                p.getPais()
            });
            encontrado = true;
            break; //  mostrar el primero que coincida
        }

        aux = aux.siguiente;
    }

    tblproducto.setModel(tblModel);

    if (!encontrado) {
        javax.swing.JOptionPane.showMessageDialog(this, "Producto no encontrado.");
    }
    }//GEN-LAST:event_btnbuscarproductoActionPerformed

    private void btneliminarproductoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btneliminarproductoActionPerformed
        int fila = tblproducto.getSelectedRow();
         if (fila == -1) {
             javax.swing.JOptionPane.showMessageDialog(this, "Seleccione una fila para eliminar.");
             return;
        }
        tblModel.removeRow(fila);
    }//GEN-LAST:event_btneliminarproductoActionPerformed

    
    private void btnmostrarproductoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnmostrarproductoActionPerformed
       tblModel.setRowCount(0); 
    NodoProducto aux = lista.inicio;

    while (aux != null) {
        ClaseProducto p = aux.dato;

        tblModel.addRow(new Object[]{
            p.getNombre(),
            p.getEdad(),
            p.getMaterial(),
            p.getGarantia(),
            p.getPais()
        });

        aux = aux.siguiente;
    }

    tblproducto.setModel(tblModel); 
    }//GEN-LAST:event_btnmostrarproductoActionPerformed

    private void btncerrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btncerrarActionPerformed
        this.dispose();
        // cerramos sesion
        Login login = new Login();
        login.setVisible(true);
    }//GEN-LAST:event_btncerrarActionPerformed

    private void btnvolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnvolverActionPerformed
        // menu
        Menu menu = new Menu();
        menu.setVisible(true);
        this.dispose();

    }//GEN-LAST:event_btnvolverActionPerformed

    public static void main(String[] args) {
    java.awt.EventQueue.invokeLater(new Runnable() {
        public void run() {
            new Productos().setVisible(true);
        }
    });
}
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnagregarproducto;
    private javax.swing.JButton btnbuscarproducto;
    private javax.swing.JButton btncerrar;
    private javax.swing.JButton btneliminarproducto;
    private javax.swing.JButton btnlimpiarproducto;
    private javax.swing.JButton btnmostrarproducto;
    private javax.swing.JButton btnvolver;
    private javax.swing.JComboBox<String> cbxedad1;
    private javax.swing.JComboBox<String> cbxgarantía;
    private javax.swing.JComboBox<String> cbxmaterial;
    private javax.swing.JComboBox<String> cbxpais;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblusuario;
    private javax.swing.JTable tblproducto;
    private javax.swing.JTextField txtnombre;
    // End of variables declaration//GEN-END:variables

    private void limpiarCampos() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }


}
