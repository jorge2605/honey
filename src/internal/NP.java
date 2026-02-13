package internal;

import Conexiones.Conexion;
import com.mxrck.autocompleter.TextAutoCompleter;
import controlador.ManejarCarpetas;
import java.io.File;
import java.io.IOException;
import javax.swing.JOptionPane;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JFileChooser;
import javax.swing.JTextField;

public class NP extends javax.swing.JInternalFrame {

    public String numEmpleado;
    TextAutoCompleter au;

    public final void agregarNumeroParte() {
        if (au != null) {
            au.removeAllItems();
        }
        try {
            au = new TextAutoCompleter(txtPNP);
            Connection con = new Conexion().getConexion();
            Statement st = con.createStatement();
            String sql = "select distinct(PNProveedor) from rollos order by PNProveedor asc";
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                au.addItem(rs.getString("PNProveedor"));
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al agregar los numeros de parte: " + e, "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public final void insertarNumeroParte() {
        if (txtPNH.getText().equals("")) {
            JOptionPane.showMessageDialog(this, "El campo numero de parte honeywell no debe estar vacio", "Advertecia", JOptionPane.WARNING_MESSAGE);
        } else if (txtPNP.getText().equals("")) {
            JOptionPane.showMessageDialog(this, "El campo numero de parte proveedor no debe estar vacio", "Advertecia", JOptionPane.WARNING_MESSAGE);
        } else if (txtProveedor.getText().equals("")) {
            JOptionPane.showMessageDialog(this, "El campo proveedor no debe estar vacio", "Advertecia", JOptionPane.WARNING_MESSAGE);
        } else if (txtRack.getText().equals("")) {
            JOptionPane.showMessageDialog(this, "El campo rack no debe estar vacio", "Advertecia", JOptionPane.WARNING_MESSAGE);
        } else if (txtNivel.getText().equals("")) {
            JOptionPane.showMessageDialog(this, "El campo nivel no debe estar vacio", "Advertecia", JOptionPane.WARNING_MESSAGE);
        } else if (txtDescripcion.getText().equals("")) {
            JOptionPane.showMessageDialog(this, "El campo descripcion no debe estar vacio", "Advertecia", JOptionPane.WARNING_MESSAGE);
        } else {
            try {
                Connection con = new Conexion().getConexion();
                String sql = "insert into rollos (PNHoneywell, PNProveedor, Proveedor, Rack, Nivel, UserID, "
                        + "Descripcion, IdTipo, LocalidadPiso, NivelUso, HorasVida, activo) values(?,?,?,?,?,?,?,?,?,?,?,?)";
                PreparedStatement pst = con.prepareStatement(sql);

                pst.setString(1, txtPNH.getText());
                pst.setString(2, txtPNP.getText());
                pst.setString(3, txtProveedor.getText());
                pst.setString(4, txtRack.getText());
                pst.setString(5, txtNivel.getText());
                pst.setString(6, txtUsuario.getText());
                pst.setString(7, txtDescripcion.getText());
                pst.setInt(8, 1);
                pst.setString(9, txtLocalidad.getText());
                pst.setString(10, txtUso.getText());
                pst.setString(11, txtHoras.getText());
                pst.setBoolean(12, true);

                int n = pst.executeUpdate();

                if (n > 0) {
                    JOptionPane.showMessageDialog(this, "Datos guardados exitosamente");
                    limpiarFormulario();
                } else {
                    JOptionPane.showMessageDialog(this, "Los datos no se guardados con exito", "Error", JOptionPane.ERROR_MESSAGE);
                }

            } catch (SQLException e) {
                JOptionPane.showMessageDialog(this, "Error al insertar numero de parte a la base de datos: " + e, "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public final void formatearTexto(JTextField txt) {
        if (txt.getText().contains("'")) {
            JOptionPane.showMessageDialog(this, "Lo siento, este campo no admite caracteres especiales", "Advertencia", JOptionPane.WARNING_MESSAGE);
            txt.setText(txt.getText().replaceAll("'", ""));
        }
    }

    public final void limpiarFormulario() {
        txtDescripcion.setText("");
        txtNivel.setText("");
        txtPNH.setText("");
        txtPNP.setText("");
        txtProveedor.setText("");
        txtRack.setText("");
        txtHoras.setText("");
        txtLocalidad.setText("");
        txtUso.setText("");
    }
    
    public final void agregarRuta() {
        try {
            ManejarCarpetas man = new ManejarCarpetas();
            btnCarpeta.setText(man.leerRuta());
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Error al leer ruta de guardado XML: " + ex, "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public NP(String numEmpleado) {
        initComponents();
        this.numEmpleado = numEmpleado;
        txtUsuario.setText(numEmpleado);
        agregarRuta();
        agregarNumeroParte();
        ((javax.swing.plaf.basic.BasicInternalFrameUI) this.getUI()).setNorthPane(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        btnCarpeta = new javax.swing.JButton();
        jLabel7 = new javax.swing.JLabel();
        txtUsuario = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        txtPNH = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        txtPNP = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtDescripcion = new javax.swing.JTextArea();
        jLabel4 = new javax.swing.JLabel();
        txtProveedor = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        txtRack = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        txtNivel = new javax.swing.JTextField();
        jLabel9 = new javax.swing.JLabel();
        txtLocalidad = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        txtUso = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        txtHoras = new javax.swing.JTextField();
        jLabel1 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        btnGuardar = new javax.swing.JButton();
        btnLimpiar = new javax.swing.JButton();

        setBorder(null);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new java.awt.BorderLayout());

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        java.awt.GridBagLayout jPanel2Layout = new java.awt.GridBagLayout();
        jPanel2Layout.columnWeights = new double[] {1.0, 1.0};
        jPanel2.setLayout(jPanel2Layout);

        btnCarpeta.setBackground(new java.awt.Color(255, 255, 255));
        btnCarpeta.setFont(new java.awt.Font("Bahnschrift", 1, 10)); // NOI18N
        btnCarpeta.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/folder.png"))); // NOI18N
        btnCarpeta.setBorder(null);
        btnCarpeta.setBorderPainted(false);
        btnCarpeta.setContentAreaFilled(false);
        btnCarpeta.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnCarpeta.setFocusPainted(false);
        btnCarpeta.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCarpetaActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.LINE_START;
        gridBagConstraints.insets = new java.awt.Insets(13, 62, 13, 62);
        jPanel2.add(btnCarpeta, gridBagConstraints);

        jLabel7.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(51, 51, 51));
        jLabel7.setText("Usuario");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(0, 62, 0, 62);
        jPanel2.add(jLabel7, gridBagConstraints);

        txtUsuario.setEditable(false);
        txtUsuario.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(10, 62, 10, 62);
        jPanel2.add(txtUsuario, gridBagConstraints);

        jLabel2.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(51, 51, 51));
        jLabel2.setText("Numero de parte Honeywell");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(0, 62, 0, 62);
        jPanel2.add(jLabel2, gridBagConstraints);

        txtPNH.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        txtPNH.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtPNHFocusLost(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(10, 62, 10, 62);
        jPanel2.add(txtPNH, gridBagConstraints);

        jLabel3.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(51, 51, 51));
        jLabel3.setText("Numero de parte Proveedor");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(0, 62, 0, 62);
        jPanel2.add(jLabel3, gridBagConstraints);

        txtPNP.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        txtPNP.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtPNPFocusLost(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(10, 62, 10, 62);
        jPanel2.add(txtPNP, gridBagConstraints);

        jLabel8.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(51, 51, 51));
        jLabel8.setText("Descripcion");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(0, 62, 0, 62);
        jPanel2.add(jLabel8, gridBagConstraints);

        txtDescripcion.setColumns(20);
        txtDescripcion.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        txtDescripcion.setLineWrap(true);
        txtDescripcion.setRows(5);
        txtDescripcion.setWrapStyleWord(true);
        jScrollPane1.setViewportView(txtDescripcion);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(10, 62, 10, 62);
        jPanel2.add(jScrollPane1, gridBagConstraints);

        jLabel4.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(51, 51, 51));
        jLabel4.setText("Proveedor");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(0, 62, 0, 62);
        jPanel2.add(jLabel4, gridBagConstraints);

        txtProveedor.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        txtProveedor.addFocusListener(new java.awt.event.FocusAdapter() {
            public void focusLost(java.awt.event.FocusEvent evt) {
                txtProveedorFocusLost(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(10, 62, 10, 62);
        jPanel2.add(txtProveedor, gridBagConstraints);

        jLabel5.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(51, 51, 51));
        jLabel5.setText("Rack");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(0, 62, 0, 62);
        jPanel2.add(jLabel5, gridBagConstraints);

        txtRack.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(10, 62, 10, 62);
        jPanel2.add(txtRack, gridBagConstraints);

        jLabel6.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(51, 51, 51));
        jLabel6.setText("Nivel");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(0, 62, 0, 62);
        jPanel2.add(jLabel6, gridBagConstraints);

        txtNivel.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(10, 62, 10, 62);
        jPanel2.add(txtNivel, gridBagConstraints);

        jLabel9.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(51, 51, 51));
        jLabel9.setText("Localidad Piso");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(0, 62, 0, 62);
        jPanel2.add(jLabel9, gridBagConstraints);

        txtLocalidad.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(10, 62, 10, 62);
        jPanel2.add(txtLocalidad, gridBagConstraints);

        jLabel10.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(51, 51, 51));
        jLabel10.setText("Nivel uso");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(0, 62, 0, 62);
        jPanel2.add(jLabel10, gridBagConstraints);

        txtUso.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(10, 62, 10, 62);
        jPanel2.add(txtUso, gridBagConstraints);

        jLabel11.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(51, 51, 51));
        jLabel11.setText("Horas de vida");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(0, 62, 0, 62);
        jPanel2.add(jLabel11, gridBagConstraints);

        txtHoras.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(10, 62, 10, 62);
        jPanel2.add(txtHoras, gridBagConstraints);

        jPanel1.add(jPanel2, java.awt.BorderLayout.CENTER);

        jLabel1.setBackground(new java.awt.Color(153, 51, 0));
        jLabel1.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(153, 0, 0));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel1.setText("Agregar numero de parte");
        jPanel1.add(jLabel1, java.awt.BorderLayout.NORTH);

        jPanel3.setBackground(new java.awt.Color(250, 250, 250));
        jPanel3.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 100, 10));

        btnGuardar.setBackground(new java.awt.Color(0, 102, 255));
        btnGuardar.setFont(new java.awt.Font("Bahnschrift", 1, 24)); // NOI18N
        btnGuardar.setForeground(new java.awt.Color(255, 255, 255));
        btnGuardar.setText("Guardar");
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarActionPerformed(evt);
            }
        });
        jPanel3.add(btnGuardar);

        btnLimpiar.setBackground(new java.awt.Color(204, 0, 0));
        btnLimpiar.setFont(new java.awt.Font("Bahnschrift", 1, 24)); // NOI18N
        btnLimpiar.setForeground(new java.awt.Color(255, 255, 255));
        btnLimpiar.setText("Cancelar");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });
        jPanel3.add(btnLimpiar);

        jPanel1.add(jPanel3, java.awt.BorderLayout.PAGE_END);

        getContentPane().add(jPanel1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        insertarNumeroParte();
        agregarNumeroParte();
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        limpiarFormulario();
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void txtPNHFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtPNHFocusLost
        formatearTexto(txtPNH);
    }//GEN-LAST:event_txtPNHFocusLost

    private void txtPNPFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtPNPFocusLost
        formatearTexto(txtPNP);
    }//GEN-LAST:event_txtPNPFocusLost

    private void txtProveedorFocusLost(java.awt.event.FocusEvent evt) {//GEN-FIRST:event_txtProveedorFocusLost
        formatearTexto(txtProveedor);
    }//GEN-LAST:event_txtProveedorFocusLost

    private void btnCarpetaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCarpetaActionPerformed
        JFileChooser SelectArchivo = new JFileChooser();
        SelectArchivo.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        SelectArchivo.setMultiSelectionEnabled(true);
        ManejarCarpetas manejar = new ManejarCarpetas();

        if (SelectArchivo.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
            try {
                File carpeta = SelectArchivo.getSelectedFile();
                manejar.guardarRuta(carpeta);
            } catch (IOException ex) {
                Logger.getLogger(NP.class.getName()).log(Level.SEVERE, null, ex);
            }
        }
        agregarRuta();
    }//GEN-LAST:event_btnCarpetaActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCarpeta;
    private javax.swing.JButton btnGuardar;
    private javax.swing.JButton btnLimpiar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextArea txtDescripcion;
    private javax.swing.JTextField txtHoras;
    private javax.swing.JTextField txtLocalidad;
    private javax.swing.JTextField txtNivel;
    private javax.swing.JTextField txtPNH;
    private javax.swing.JTextField txtPNP;
    private javax.swing.JTextField txtProveedor;
    private javax.swing.JTextField txtRack;
    private javax.swing.JTextField txtUso;
    private javax.swing.JTextField txtUsuario;
    // End of variables declaration//GEN-END:variables
}
