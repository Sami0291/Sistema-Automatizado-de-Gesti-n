
package Usuario;

import INICIO.Login;
import INICIO.Menu;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;


public class Usuario extends javax.swing.JFrame {

    
    private DefaultTableModel modelo;

    
    private String usuarioOriginalEnEdicion = "";

    public Usuario() {
        initComponents();

        
        modelo = new DefaultTableModel(
            new String[]{"Nombre", "Apellido", "Cargo", "Usuario"},
            0
        );
        jTable1.setModel(modelo);

        
        cargarTabla();

        
        jTable1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                cargarFilaEnFormulario();
            }
        });

        
        btnAgregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                agregarUsuario();
            }
        });

        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                buscarUsuario();
            }
        });

        btnEditar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                editarUsuario();
            }
        });

        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                eliminarUsuario();
            }
        });
    }

    
    private void cargarTabla() {
        modelo.setRowCount(0); 

        NodoUsuario aux = ListaUsuarios.lista.inicio;
        while (aux != null) {
            ClaseUsuario u = aux.dato;
            modelo.addRow(new Object[]{
                u.getNombre(),
                u.getApellido(),
                u.getCargo(),
                u.getUsuario()
            });
            aux = aux.siguiente;
        }
    }

    
    private void cargarFilaEnFormulario() {
        int fila = jTable1.getSelectedRow();
        if (fila == -1) return; 

        txtNombreUsuario.setText(modelo.getValueAt(fila, 0).toString());
        txtApellidoUsuario.setText(modelo.getValueAt(fila, 1).toString());
        ComboBoxCargo.setSelectedItem(modelo.getValueAt(fila, 2).toString());
        btnUsuario.setText(modelo.getValueAt(fila, 3).toString());

        
        usuarioOriginalEnEdicion = modelo.getValueAt(fila, 3).toString();

        
        txtContraseña.setText("");
    }

    
    private void agregarUsuario() {
        String nombre    = txtNombreUsuario.getText().trim();
        String apellido  = txtApellidoUsuario.getText().trim();
        String cargo     = ComboBoxCargo.getSelectedItem().toString();
        String usuario   = btnUsuario.getText().trim();
        String contrasena = txtContraseña.getText().trim();

        // Validamos que todos los campos estén llenos
        if (nombre.isEmpty() || apellido.isEmpty() || usuario.isEmpty() || contrasena.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor complete todos los campos.");
            return;
        }

        // Verificamos que el nombre de usuario no exista ya en la lista
        if (ListaUsuarios.lista.buscarPorUsuario(usuario) != null) {
            JOptionPane.showMessageDialog(this, "Ya existe un usuario con ese nombre de usuario.");
            return;
        }

        // lo agregamos a la lista global
        ClaseUsuario nuevo = new ClaseUsuario(nombre, apellido, cargo, usuario, contrasena);
        ListaUsuarios.lista.agregar(nuevo);

        
        cargarTabla();
        limpiarCampos();

        JOptionPane.showMessageDialog(this, "Usuario agregado correctamente.\nYa puede iniciar sesión con: " + usuario);
    }

    
    private void buscarUsuario() {
        String usuario = btnUsuario.getText().trim();

        if (usuario.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Escriba el nombre de usuario a buscar en el campo Usuario.");
            return;
        }

        ClaseUsuario encontrado = ListaUsuarios.lista.buscarPorUsuario(usuario);

        if (encontrado != null) {
            
            txtNombreUsuario.setText(encontrado.getNombre());
            txtApellidoUsuario.setText(encontrado.getApellido());
            ComboBoxCargo.setSelectedItem(encontrado.getCargo());
            txtContraseña.setText("");  // no mostramos la contraseña
            usuarioOriginalEnEdicion = encontrado.getUsuario();

            
            for (int i = 0; i < modelo.getRowCount(); i++) {
                if (modelo.getValueAt(i, 3).toString().equalsIgnoreCase(usuario)) {
                    jTable1.setRowSelectionInterval(i, i);
                    break;
                }
            }
        } else {
            JOptionPane.showMessageDialog(this, "No se encontró ningún usuario con ese nombre.");
        }
    }

    
    private void editarUsuario() {
        if (usuarioOriginalEnEdicion.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Primero busque o seleccione un usuario de la tabla.");
            return;
        }

        String nombre    = txtNombreUsuario.getText().trim();
        String apellido  = txtApellidoUsuario.getText().trim();
        String cargo     = ComboBoxCargo.getSelectedItem().toString();
        String usuario   = btnUsuario.getText().trim();
        String contrasena = txtContraseña.getText().trim();

        if (nombre.isEmpty() || apellido.isEmpty() || usuario.isEmpty() || contrasena.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Por favor complete todos los campos para editar.");
            return;
        }

        
        boolean editado = ListaUsuarios.lista.editar(
            usuarioOriginalEnEdicion, nombre, apellido, cargo, usuario, contrasena
        );

        if (editado) {
            cargarTabla();
            limpiarCampos();
            JOptionPane.showMessageDialog(this, "Usuario editado correctamente.");
        } else {
            JOptionPane.showMessageDialog(this, "No se pudo editar el usuario.");
        }
    }

    // Botón ELIMINAR 
    private void eliminarUsuario() {
        int fila = jTable1.getSelectedRow();

        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Seleccione un usuario de la tabla para eliminar.");
            return;
        }

        String usuario = modelo.getValueAt(fila, 3).toString();

        int confirmacion = JOptionPane.showConfirmDialog(
            this,
            "¿Está seguro que desea eliminar al usuario: " + usuario + "?",
            "Confirmar eliminación",
            JOptionPane.YES_NO_OPTION
        );

        if (confirmacion == JOptionPane.YES_OPTION) {
            ListaUsuarios.lista.eliminar(usuario);
            cargarTabla();
            limpiarCampos();
            JOptionPane.showMessageDialog(this, "Usuario eliminado correctamente.");
        }
    }

    
    private void limpiarCampos() {
        txtNombreUsuario.setText("");
        txtApellidoUsuario.setText("");
        btnUsuario.setText("");
        txtContraseña.setText("");
        ComboBoxCargo.setSelectedIndex(0);
        usuarioOriginalEnEdicion = "";
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        btnvolver = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jPanel1 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        txtNombreUsuario = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtApellidoUsuario = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        ComboBoxCargo = new javax.swing.JComboBox<>();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        txtContraseña = new javax.swing.JTextField();
        btnUsuario = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        btnAgregar = new javax.swing.JButton();
        btnBuscar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnEditar = new javax.swing.JButton();
        tblUsuario = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(204, 141, 179));
        setMinimumSize(new java.awt.Dimension(900, 710));
        setPreferredSize(new java.awt.Dimension(900, 710));

        jPanel2.setBackground(new java.awt.Color(204, 141, 179));
        jPanel2.setMinimumSize(new java.awt.Dimension(890, 680));
        jPanel2.setPreferredSize(new java.awt.Dimension(890, 680));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel3.setBackground(new java.awt.Color(125, 59, 83));
        jPanel3.setMinimumSize(new java.awt.Dimension(860, 50));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnvolver.setBackground(new java.awt.Color(125, 59, 83));
        btnvolver.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/menu.png"))); // NOI18N
        btnvolver.setBorder(null);
        btnvolver.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnvolverActionPerformed(evt);
            }
        });
        jPanel3.add(btnvolver, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 10, 40, 40));

        jLabel1.setFont(new java.awt.Font("Cambria", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/usuario.png"))); // NOI18N
        jLabel1.setText("Usuario");
        jPanel3.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 0, -1, 50));

        jButton1.setBackground(new java.awt.Color(125, 59, 83));
        jButton1.setFont(new java.awt.Font("Cambria", 1, 14)); // NOI18N
        jButton1.setForeground(new java.awt.Color(239, 153, 182));
        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/cerrar-sesion.png"))); // NOI18N
        jButton1.setText("CERRAR SESIÓN");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel3.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(710, 10, 180, 40));

        jPanel2.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 910, 60));

        jPanel1.setBackground(new java.awt.Color(204, 141, 179));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        jLabel2.setText("Nombre:");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 20, 90, 40));

        txtNombreUsuario.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        jPanel1.add(txtNombreUsuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 20, 210, 30));

        jLabel3.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        jLabel3.setText("Apellido:");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 10, 80, 40));

        txtApellidoUsuario.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        jPanel1.add(txtApellidoUsuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 10, 210, 30));

        jLabel4.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        jLabel4.setText("Cargo:");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 100, 90, 30));

        ComboBoxCargo.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        ComboBoxCargo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Administrador", "Almacen", "Ventas" }));
        jPanel1.add(ComboBoxCargo, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 100, 140, 30));

        jLabel6.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        jLabel6.setText("Usuario:");
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 70, -1, -1));

        jLabel7.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        jLabel7.setText("Contraseña:");
        jPanel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(340, 70, -1, -1));

        txtContraseña.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        txtContraseña.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtContraseñaActionPerformed(evt);
            }
        });
        jPanel1.add(txtContraseña, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 60, 210, 30));

        btnUsuario.setFont(new java.awt.Font("Cambria", 0, 14)); // NOI18N
        jPanel1.add(btnUsuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 60, 190, 30));

        jPanel2.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 120, 660, 150));

        jLabel5.setFont(new java.awt.Font("Cambria", 1, 36)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(242, 242, 242));
        jLabel5.setText("REGISTRA UN USUARIO");
        jPanel2.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(180, 80, 450, 30));

        btnAgregar.setBackground(new java.awt.Color(206, 240, 253));
        btnAgregar.setFont(new java.awt.Font("Cambria", 1, 14)); // NOI18N
        btnAgregar.setForeground(new java.awt.Color(51, 51, 51));
        btnAgregar.setText("Agregar");
        jPanel2.add(btnAgregar, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 280, 110, 30));

        btnBuscar.setBackground(new java.awt.Color(206, 240, 253));
        btnBuscar.setFont(new java.awt.Font("Cambria", 1, 14)); // NOI18N
        btnBuscar.setForeground(new java.awt.Color(51, 51, 51));
        btnBuscar.setText("Buscar");
        jPanel2.add(btnBuscar, new org.netbeans.lib.awtextra.AbsoluteConstraints(280, 280, 110, 30));

        btnEliminar.setBackground(new java.awt.Color(206, 240, 253));
        btnEliminar.setFont(new java.awt.Font("Cambria", 1, 14)); // NOI18N
        btnEliminar.setForeground(new java.awt.Color(51, 51, 51));
        btnEliminar.setText("Eliminar");
        jPanel2.add(btnEliminar, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 280, 110, 30));

        btnEditar.setBackground(new java.awt.Color(206, 240, 253));
        btnEditar.setFont(new java.awt.Font("Cambria", 1, 14)); // NOI18N
        btnEditar.setForeground(new java.awt.Color(51, 51, 51));
        btnEditar.setText("Editar");
        jPanel2.add(btnEditar, new org.netbeans.lib.awtextra.AbsoluteConstraints(540, 280, 110, 30));

        tblUsuario.setBorder(null);

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        tblUsuario.setViewportView(jTable1);

        jPanel2.add(tblUsuario, new org.netbeans.lib.awtextra.AbsoluteConstraints(140, 340, 560, 270));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, 905, Short.MAX_VALUE)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(24, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    // Botón VOLVER: regresa al Menú principal
    private void btnvolverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnvolverActionPerformed
        Menu menu = new Menu();
        menu.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnvolverActionPerformed

    // Botón CERRAR SESIÓN: vuelve al Login
    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        Login login = new Login();
        login.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jButton1ActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Usuario().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> ComboBoxCargo;
    private javax.swing.JButton btnAgregar;
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JTextField btnUsuario;
    private javax.swing.JButton btnvolver;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JTable jTable1;
    private javax.swing.JScrollPane tblUsuario;
    private javax.swing.JTextField txtApellidoUsuario;
    private javax.swing.JTextField txtContraseña;
    private javax.swing.JTextField txtNombreUsuario;
    // End of variables declaration//GEN-END:variables
}
