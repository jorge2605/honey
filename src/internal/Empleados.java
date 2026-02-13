package internal;

import Conexiones.Conexion;
import controlador.SoloNumeros;
import javax.swing.JOptionPane;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Connection;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.text.AbstractDocument;

public class Empleados extends javax.swing.JInternalFrame {

    public String numEmpleado;
    
    public final void agregarRol() {
        try {
            cmbRol.removeAllItems();
            cmbRol.addItem("Seleccionar");
            Connection con = new Conexion().getConexion();
            Statement st = con.createStatement();
            String sql = "select * from AccessType";
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                cmbRol.addItem(rs.getString("Access_Description"));
            }
        } catch(SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al agregar roles", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public final void insertarEmpleado() {
        if (txtNombre.getText().equals("")) {
            JOptionPane.showMessageDialog(this, "Favor de ingresar nombre", "Advertencia", JOptionPane.WARNING_MESSAGE);
        } else if (txtPassword.getText().equals("")) {
            JOptionPane.showMessageDialog(this, "Favor de ingresar contraseña", "Advertencia", JOptionPane.WARNING_MESSAGE);
        } else if (txtReloj.getText().equals("")) {
            JOptionPane.showMessageDialog(this, "Favor de ingresar numero de reloj", "Advertencia", JOptionPane.WARNING_MESSAGE);
        } else if (cmbRol.getSelectedItem().equals("Seleccionar")) {
            JOptionPane.showMessageDialog(this, "Debes seleccionar el rol del usaurio", "Advertencia", JOptionPane.WARNING_MESSAGE);
        } else {
            try {
                Connection con = new Conexion().getConexion();
                String sql = "insert into Operator (EID_Operator, Name_Operator, Password) values(?,?,?)";
                PreparedStatement pst = con.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS);
                
                pst.setString(1, txtReloj.getText());
                pst.setString(2, txtNombre.getText());
                pst.setString(3, txtPassword.getText());
                
                int n = pst.executeUpdate();
                
                if (n > 0) {
                    try (ResultSet rs = pst.getGeneratedKeys()) {
                        if (rs.next()) {
                            int idGenerado = rs.getInt(1);
                            PreparedStatement pst1 = con.prepareStatement("insert into UserAccess (ID_Operator, ID_Access) values(?,?)");
                            
                            pst1.setInt(1, idGenerado);
                            pst1.setInt(2, cmbRol.getSelectedIndex());
                            
                            pst1.executeUpdate();
                        }
                    }
                }
                
            } catch (SQLException e) {
                Logger.getLogger(Empleados.class.getName()).log(Level.SEVERE, null, e);
                JOptionPane.showMessageDialog(this, "Error al insertar datos de empleado", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    public Empleados(String numEmpleado) {
        initComponents();
        this.numEmpleado = numEmpleado;
        agregarRol();
        ((AbstractDocument) txtReloj.getDocument()).setDocumentFilter(new SoloNumeros());
        ((javax.swing.plaf.basic.BasicInternalFrameUI) this.getUI()).setNorthPane(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        txtReloj = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtPassword = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        cmbRol = new javax.swing.JComboBox<>();
        btnGuardar = new javax.swing.JButton();

        setBorder(null);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new java.awt.BorderLayout());

        jLabel1.setBackground(new java.awt.Color(153, 51, 0));
        jLabel1.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(153, 0, 0));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel1.setText("Agregar Usuario");
        jPanel1.add(jLabel1, java.awt.BorderLayout.NORTH);

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setForeground(new java.awt.Color(255, 255, 255));
        java.awt.GridBagLayout jPanel2Layout = new java.awt.GridBagLayout();
        jPanel2Layout.columnWeights = new double[] {11.0};
        jPanel2.setLayout(jPanel2Layout);

        jLabel2.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel2.setText("Numero de reloj");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(7, 50, 7, 50);
        jPanel2.add(jLabel2, gridBagConstraints);

        txtReloj.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(7, 50, 7, 50);
        jPanel2.add(txtReloj, gridBagConstraints);

        jLabel3.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel3.setText("Nombre");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(7, 50, 7, 50);
        jPanel2.add(jLabel3, gridBagConstraints);

        txtNombre.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(7, 50, 7, 50);
        jPanel2.add(txtNombre, gridBagConstraints);

        jLabel5.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel5.setText("Contraseña");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(7, 50, 7, 50);
        jPanel2.add(jLabel5, gridBagConstraints);

        txtPassword.setFont(new java.awt.Font("Arial", 0, 18)); // NOI18N
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(7, 50, 7, 50);
        jPanel2.add(txtPassword, gridBagConstraints);

        jLabel4.setFont(new java.awt.Font("Arial", 1, 14)); // NOI18N
        jLabel4.setText("Rol");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(7, 50, 7, 50);
        jPanel2.add(jLabel4, gridBagConstraints);

        cmbRol.setFont(new java.awt.Font("Arial", 0, 14)); // NOI18N
        cmbRol.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(7, 50, 7, 50);
        jPanel2.add(cmbRol, gridBagConstraints);

        btnGuardar.setBackground(new java.awt.Color(51, 102, 255));
        btnGuardar.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        btnGuardar.setForeground(new java.awt.Color(255, 255, 255));
        btnGuardar.setText("Guardar");
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(7, 50, 7, 50);
        jPanel2.add(btnGuardar, gridBagConstraints);

        jPanel1.add(jPanel2, java.awt.BorderLayout.CENTER);

        getContentPane().add(jPanel1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        insertarEmpleado();
    }//GEN-LAST:event_btnGuardarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnGuardar;
    private javax.swing.JComboBox<String> cmbRol;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtPassword;
    private javax.swing.JTextField txtReloj;
    // End of variables declaration//GEN-END:variables
}
