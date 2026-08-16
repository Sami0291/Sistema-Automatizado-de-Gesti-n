package Inventario;


import INICIO.Menu;
import INICIO.Login;
import INICIO.SesionUsuario;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.JOptionPane;


import javax.swing.table.DefaultTableModel;


public class Inventario extends javax.swing.JFrame{

    DefaultTableModel modelo;
    ListaEnlazadaInventario lista = new ListaEnlazadaInventario();
    
    
    
    public Inventario() {   
        initComponents();
        setLocationRelativeTo(null);
         lblusuario.setText(SesionUsuario.usuario);  
         txtfechaactual.setText(fecha());
         
        modelo = new DefaultTableModel(
        new Object[]{"Almacen", "Fecha de ingreso", "Producto", "Cantidad",
                     "Estado", "Categoría"}, 0
    );

        tblinventario.setModel(modelo);
       

    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        btnagregarinventario = new javax.swing.JButton();
        btnmostrarinventario = new javax.swing.JButton();
        btneliminarinventario = new javax.swing.JButton();
        btnlimpiarinventario = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jLabel10 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        txtProducto = new javax.swing.JTextField();
        cmbestadoProducto = new javax.swing.JComboBox<>();
        cmbcategoriaProducto = new javax.swing.JComboBox<>();
        txtfechaactual = new javax.swing.JLabel();
        ComboBoxAlmacen = new javax.swing.JComboBox<>();
        txtCantidad = new javax.swing.JTextField();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblinventario = new javax.swing.JTable();
        jPanel3 = new javax.swing.JPanel();
        btncerrar = new javax.swing.JButton();
        btnvolverinventario = new javax.swing.JButton();
        lblusuario = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(255, 255, 255));
        setFocusTraversalPolicyProvider(true);
        setMaximumSize(new java.awt.Dimension(980, 770));
        setMinimumSize(new java.awt.Dimension(980, 770));
        setPreferredSize(new java.awt.Dimension(980, 770));
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel2.setBackground(new java.awt.Color(204, 141, 179));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnagregarinventario.setBackground(new java.awt.Color(206, 240, 253));
        btnagregarinventario.setFont(new java.awt.Font("Cambria", 1, 14)); // NOI18N
        btnagregarinventario.setForeground(new java.awt.Color(51, 51, 51));
        btnagregarinventario.setText("AGREGAR");
        btnagregarinventario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnagregarinventarioActionPerformed(evt);
            }
        });
        jPanel2.add(btnagregarinventario, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 430, 150, 40));

        btnmostrarinventario.setBackground(new java.awt.Color(206, 240, 253));
        btnmostrarinventario.setFont(new java.awt.Font("Cambria", 1, 14)); // NOI18N
        btnmostrarinventario.setForeground(new java.awt.Color(51, 51, 51));
        btnmostrarinventario.setText("MOSTRAR");
        btnmostrarinventario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnmostrarinventarioActionPerformed(evt);
            }
        });
        jPanel2.add(btnmostrarinventario, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 430, 150, 40));

        btneliminarinventario.setBackground(new java.awt.Color(206, 240, 253));
        btneliminarinventario.setFont(new java.awt.Font("Cambria", 1, 14)); // NOI18N
        btneliminarinventario.setForeground(new java.awt.Color(51, 51, 51));
        btneliminarinventario.setText("ELIMINAR");
        btneliminarinventario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btneliminarinventarioActionPerformed(evt);
            }
        });
        jPanel2.add(btneliminarinventario, new org.netbeans.lib.awtextra.AbsoluteConstraints(750, 430, 150, 40));

        btnlimpiarinventario.setBackground(new java.awt.Color(206, 240, 253));
        btnlimpiarinventario.setFont(new java.awt.Font("Cambria", 1, 14)); // NOI18N
        btnlimpiarinventario.setForeground(new java.awt.Color(51, 51, 51));
        btnlimpiarinventario.setText("LIMPIAR");
        btnlimpiarinventario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnlimpiarinventarioActionPerformed(evt);
            }
        });
        jPanel2.add(btnlimpiarinventario, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 430, 150, 40));

        jPanel1.setBackground(new java.awt.Color(204, 141, 179));
        jPanel1.setForeground(new java.awt.Color(232, 180, 22));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel10.setFont(new java.awt.Font("Artifakt Element Medium", 1, 20)); // NOI18N
        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/ubicacion.png"))); // NOI18N
        jPanel1.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 0, 40, 45));

        jLabel4.setFont(new java.awt.Font("Cambria", 1, 14)); // NOI18N
        jLabel4.setText("ALMACÉN:");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 0, -1, 45));

        jLabel2.setFont(new java.awt.Font("Cambria", 1, 14)); // NOI18N
        jLabel2.setText("PRODUCTO:");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 90, 90, 45));

        jLabel3.setFont(new java.awt.Font("Cambria", 1, 14)); // NOI18N
        jLabel3.setText("CANTIDAD:");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 140, -1, 45));

        jLabel6.setFont(new java.awt.Font("Cambria", 1, 14)); // NOI18N
        jLabel6.setText("FECHA DE INGRESO   :");
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 50, -1, 45));

        jLabel7.setFont(new java.awt.Font("Cambria", 1, 14)); // NOI18N
        jLabel7.setText("CATEGORÍA DEL PRODUCTO   :");
        jPanel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 240, 210, 45));

        jLabel8.setFont(new java.awt.Font("Cambria", 1, 14)); // NOI18N
        jLabel8.setText("ESTADO DEL PRODUCTO   :");
        jPanel1.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 190, 180, 45));

        txtProducto.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        txtProducto.setFocusCycleRoot(true);
        txtProducto.setFocusTraversalPolicyProvider(true);
        txtProducto.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtProductoActionPerformed(evt);
            }
        });
        jPanel1.add(txtProducto, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 100, 440, 30));

        cmbestadoProducto.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        cmbestadoProducto.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "NUEVO", "DAÑADO", "DEVUELTO" }));
        cmbestadoProducto.setFocusCycleRoot(true);
        cmbestadoProducto.setFocusTraversalPolicyProvider(true);
        jPanel1.add(cmbestadoProducto, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 200, 230, 30));

        cmbcategoriaProducto.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        cmbcategoriaProducto.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "MUÑECAS", "VEHICULOS DE JUETES", "JUEGOS DE MESA", "DIDÁCTICOS", "PELUCHES", "ELECTRÓNICOS" }));
        cmbcategoriaProducto.setFocusCycleRoot(true);
        cmbcategoriaProducto.setFocusTraversalPolicyProvider(true);
        jPanel1.add(cmbcategoriaProducto, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 250, 205, 30));

        txtfechaactual.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        txtfechaactual.setText("dd/MM/yyyy");
        txtfechaactual.setFocusCycleRoot(true);
        txtfechaactual.setFocusTraversalPolicyProvider(true);
        jPanel1.add(txtfechaactual, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 60, -1, -1));

        ComboBoxAlmacen.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Almacen Lima", "Almacen Ica", "Almacen Piura", "Almacen Cusco" }));
        jPanel1.add(ComboBoxAlmacen, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 10, 200, 30));
        jPanel1.add(txtCantidad, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 150, 200, 30));

        jPanel2.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 130, 760, 290));

        tblinventario.setBackground(new java.awt.Color(240, 238, 238));
        tblinventario.setFont(new java.awt.Font("Segoe UI Variable", 0, 15)); // NOI18N
        tblinventario.setAlignmentX(2.0F);
        tblinventario.setAlignmentY(2.0F);
        jScrollPane2.setViewportView(tblinventario);

        jPanel2.add(jScrollPane2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 480, 910, 220));

        jPanel3.setBackground(new java.awt.Color(125, 59, 83));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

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
        jPanel3.add(btncerrar, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 10, 170, 40));

        btnvolverinventario.setBackground(new java.awt.Color(125, 59, 83));
        btnvolverinventario.setFont(new java.awt.Font("Cambria", 1, 18)); // NOI18N
        btnvolverinventario.setForeground(new java.awt.Color(156, 65, 98));
        btnvolverinventario.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/menu.png"))); // NOI18N
        btnvolverinventario.setBorder(null);
        btnvolverinventario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnvolverinventarioActionPerformed(evt);
            }
        });
        jPanel3.add(btnvolverinventario, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 50, 40));

        lblusuario.setFont(new java.awt.Font("Cambria", 1, 18)); // NOI18N
        lblusuario.setForeground(new java.awt.Color(255, 255, 255));
        lblusuario.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/usuario.png"))); // NOI18N
        lblusuario.setText("Usuario");
        jPanel3.add(lblusuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 0, -1, -1));

        jPanel2.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1060, 60));

        jLabel1.setFont(new java.awt.Font("Cambria", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setText("GESTIÓN DE INVENTARIO");
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(250, 70, -1, -1));

        getContentPane().add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1080, 730));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtProductoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtProductoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtProductoActionPerformed

    private void btnagregarinventarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnagregarinventarioActionPerformed
        try {
            
            String ubicacion  = ComboBoxAlmacen.getSelectedItem().toString();
            String fecha      = txtfechaactual.getText();
            int    cantidad   = Integer.parseInt(txtCantidad.getText());
            String producto   = txtProducto.getText();
            String estado     = cmbestadoProducto.getSelectedItem().toString();
            String categoria  = cmbcategoriaProducto.getSelectedItem().toString();

            
            ClaseInventario obj = new ClaseInventario(
                ubicacion,
                fecha,                
                cantidad,   
                producto,
                estado,
                categoria
            );

            lista.agregar(obj);

            JOptionPane.showMessageDialog(this, "Registro agregado.");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Error: " + e.getMessage());
        }
    }//GEN-LAST:event_btnagregarinventarioActionPerformed

    private void btnvolverinventarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnvolverinventarioActionPerformed
               Menu menu = new Menu();
                menu.setVisible(true);
            this.dispose();
   
    }//GEN-LAST:event_btnvolverinventarioActionPerformed

    private void btnlimpiarinventarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnlimpiarinventarioActionPerformed
        
        ComboBoxAlmacen.setSelectedIndex(0);
        txtProducto.setText("");
        txtCantidad.setText("");
        cmbestadoProducto.setSelectedIndex(0);
        cmbcategoriaProducto.setSelectedIndex(0);
    }//GEN-LAST:event_btnlimpiarinventarioActionPerformed

    private void btnmostrarinventarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnmostrarinventarioActionPerformed
                modelo.setRowCount(0); 

                 NodoInventario aux = lista.inicio;

                    while (aux != null) {

                ClaseInventario x = aux.dato;

                modelo.addRow(new Object[]{
                x.getUbicacion(),
                x.getFechaIngreso(),
                x.getProducto(),
                x.getCantidad(),
                x.getEstado(),
                x.getCategoria()
                });

                aux = aux.siguiente;
    }

    }//GEN-LAST:event_btnmostrarinventarioActionPerformed

    private void btneliminarinventarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btneliminarinventarioActionPerformed
    int fila = tblinventario.getSelectedRow();
      if (fila == -1) {
             javax.swing.JOptionPane.showMessageDialog(this, "Seleccione una fila para eliminar.");
             return;
        }
        DefaultTableModel modelo = (DefaultTableModel) tblinventario.getModel();
        modelo.removeRow(fila);
    }//GEN-LAST:event_btneliminarinventarioActionPerformed

    private void btncerrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btncerrarActionPerformed
        this.dispose();
        
        Login login = new Login();
        login.setVisible(true);
    }//GEN-LAST:event_btncerrarActionPerformed
public static String fecha (){
        Date fecha = new Date();
        SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
        return formato.format(fecha);
    }

    public static void main(String[] args) {
    java.awt.EventQueue.invokeLater(new Runnable() {
        public void run() {
            new Inventario().setVisible(true);
        }
    });
}   
  
 


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> ComboBoxAlmacen;
    private javax.swing.JButton btnagregarinventario;
    private javax.swing.JButton btncerrar;
    private javax.swing.JButton btneliminarinventario;
    private javax.swing.JButton btnlimpiarinventario;
    private javax.swing.JButton btnmostrarinventario;
    private javax.swing.JButton btnvolverinventario;
    private javax.swing.JComboBox<String> cmbcategoriaProducto;
    private javax.swing.JComboBox<String> cmbestadoProducto;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblusuario;
    private javax.swing.JTable tblinventario;
    private javax.swing.JTextField txtCantidad;
    private javax.swing.JTextField txtProducto;
    private javax.swing.JLabel txtfechaactual;
    // End of variables declaration//GEN-END:variables

}