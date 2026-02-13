package internal;

import Conexiones.Conexion;
import com.mxrck.autocompleter.TextAutoCompleter;
import java.awt.Color;
import java.awt.Label;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class Ver extends javax.swing.JInternalFrame {

    public String numEmpleado;
    public String seleccionado = "pnhoneywell";
    
    private TextAutoCompleter au;
    
    public final void agregarNumeroParte(String campo) {
        try {
            if (au != null) {
                au.removeAllItems();
            }
            au = new TextAutoCompleter(txtBuscar);
            Connection con = new Conexion().getConexion();
            Statement st = con.createStatement();
            String sql = "select distinct " + campo + " from rollos order by " + campo + " asc";
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                au.addItem(rs.getString(campo));
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al agregar los numeros de parte: " + e, "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public final void limpiarDatos() {
        Tabla1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {},
            new String [] {
                "ID", "PN Honeywell", "PN Proveedor", "Proveedor", "Rack", "Nivel", "Usuario", "Descripcion", "Localidad", "Nivel", "Horas de vida", "Activo"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Boolean.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, false, false, true
            };
            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        Tabla1.getTableHeader().setFont(new java.awt.Font("Roboto", java.awt.Font.BOLD, 14));
        Tabla1.getTableHeader().setOpaque(false);
        Tabla1.getTableHeader().setBackground(new Color(223, 0, 38));
        Tabla1.getTableHeader().setForeground(Color.white);
        Tabla1.setRowHeight(25);
    }
    
    public final void agregarDatos(String campo) {
        try {
            limpiarDatos();
            Connection con = new Conexion().getConexion();
            Statement st = con.createStatement();
            if (!campo.equals("")) {
                campo = " where " + campo + " like '" + txtBuscar.getText() + "'";
                if (txtBuscar.getText().equals("")) {
                    campo = "";
                }
            }
            String sql = "select * from rollos " + campo + " order by idsmt desc";
            ResultSet rs = st.executeQuery(sql);
            Object datos[] = new Object[12];
            DefaultTableModel miModelo = (DefaultTableModel) Tabla1.getModel();
            while (rs.next()) {
                datos[0] = rs.getString("IDSMT");
                datos[1] = rs.getString("PNHoneywell");
                datos[2] = rs.getString("PNProveedor");
                datos[3] = rs.getString("Proveedor");
                datos[4] = rs.getString("Rack");
                datos[5] = rs.getString("Nivel");
                datos[6] = rs.getString("userid");
                datos[7] = rs.getString("Descripcion");
                datos[8] = rs.getString("localidadpiso");
                datos[9] = rs.getString("niveluso");
                datos[10] = rs.getString("HorasVida");
                datos[11] = rs.getBoolean("Activo");
                miModelo.addRow(datos);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al ver datos", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public final void mensajeOK() {
        Thread hilo = new Thread(() -> {
            lblDatos.setVisible(true);
            try {
                Thread.sleep(3000);
            } catch (InterruptedException ex) {
                Logger.getLogger(Ver.class.getName()).log(Level.SEVERE, null, ex);
            }
            lblDatos.setVisible(false);
        });
        hilo.start();
    }
    
    public Ver(String numEmpleado) {
        initComponents();
        this.numEmpleado = numEmpleado;
        agregarNumeroParte(seleccionado);
        agregarDatos("");
        lblDatos.setVisible(false);
        ((javax.swing.plaf.basic.BasicInternalFrameUI) this.getUI()).setNorthPane(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        buttonGroup1 = new javax.swing.ButtonGroup();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel2 = new javax.swing.JPanel();
        jPanel3 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        txtBuscar = new javax.swing.JTextField();
        jPanel5 = new javax.swing.JPanel();
        btnHoneywell = new javax.swing.JToggleButton();
        btnPNProveedor = new javax.swing.JToggleButton();
        btnProveedor = new javax.swing.JToggleButton();
        btnUsuario = new javax.swing.JToggleButton();
        jPanel4 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        Tabla1 = new javax.swing.JTable();
        lblDatos = new javax.swing.JLabel();

        setBorder(null);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new java.awt.BorderLayout());

        jLabel1.setBackground(new java.awt.Color(153, 51, 0));
        jLabel1.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(153, 0, 0));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel1.setText("Ver numeros de parte");
        jPanel1.add(jLabel1, java.awt.BorderLayout.NORTH);

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setLayout(new java.awt.BorderLayout());

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        java.awt.GridBagLayout jPanel3Layout = new java.awt.GridBagLayout();
        jPanel3Layout.columnWeights = new double[] {1.0};
        jPanel3.setLayout(jPanel3Layout);

        jLabel2.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(51, 51, 51));
        jLabel2.setText("Buscar");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.insets = new java.awt.Insets(4, 16, 4, 16);
        jPanel3.add(jLabel2, gridBagConstraints);

        txtBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtBuscarActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.ipadx = 300;
        gridBagConstraints.insets = new java.awt.Insets(4, 16, 4, 16);
        jPanel3.add(txtBuscar, gridBagConstraints);

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));

        buttonGroup1.add(btnHoneywell);
        btnHoneywell.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        btnHoneywell.setSelected(true);
        btnHoneywell.setText("PN Honeywell");
        btnHoneywell.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHoneywellActionPerformed(evt);
            }
        });
        jPanel5.add(btnHoneywell);

        buttonGroup1.add(btnPNProveedor);
        btnPNProveedor.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        btnPNProveedor.setText("PN Proveedor");
        btnPNProveedor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPNProveedorActionPerformed(evt);
            }
        });
        jPanel5.add(btnPNProveedor);

        buttonGroup1.add(btnProveedor);
        btnProveedor.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        btnProveedor.setText("Proveedor");
        btnProveedor.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnProveedorActionPerformed(evt);
            }
        });
        jPanel5.add(btnProveedor);

        buttonGroup1.add(btnUsuario);
        btnUsuario.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        btnUsuario.setText("Usuario");
        btnUsuario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUsuarioActionPerformed(evt);
            }
        });
        jPanel5.add(btnUsuario);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        jPanel3.add(jPanel5, gridBagConstraints);

        jPanel2.add(jPanel3, java.awt.BorderLayout.PAGE_START);

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        java.awt.GridBagLayout jPanel4Layout = new java.awt.GridBagLayout();
        jPanel4Layout.columnWeights = new double[] {1.0};
        jPanel4Layout.rowWeights = new double[] {1.0, 0.0};
        jPanel4.setLayout(jPanel4Layout);

        Tabla1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "PN Honeywell", "PN Proveedor", "Proveedor", "Rack", "Nivel", "Usuario", "Descripcion", "Localidad", "Nivel", "Horas de vida", "Activo"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Object.class, java.lang.Boolean.class
            };
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, false, false, true
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        Tabla1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                Tabla1MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(Tabla1);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        gridBagConstraints.insets = new java.awt.Insets(0, 12, 12, 12);
        jPanel4.add(jScrollPane1, gridBagConstraints);

        lblDatos.setFont(new java.awt.Font("Bahnschrift", 1, 12)); // NOI18N
        lblDatos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/ok.png"))); // NOI18N
        lblDatos.setText("Datos actualizados correctamente");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        jPanel4.add(lblDatos, gridBagConstraints);

        jPanel2.add(jPanel4, java.awt.BorderLayout.CENTER);

        jPanel1.add(jPanel2, java.awt.BorderLayout.CENTER);

        getContentPane().add(jPanel1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtBuscarActionPerformed
        agregarDatos(seleccionado);
    }//GEN-LAST:event_txtBuscarActionPerformed

    private void btnHoneywellActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHoneywellActionPerformed
        seleccionado = "pnhoneywell";
        agregarNumeroParte(seleccionado);
    }//GEN-LAST:event_btnHoneywellActionPerformed

    private void btnPNProveedorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPNProveedorActionPerformed
        seleccionado = "pnproveedor";
        agregarNumeroParte(seleccionado);
    }//GEN-LAST:event_btnPNProveedorActionPerformed

    private void btnProveedorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProveedorActionPerformed
        seleccionado = "proveedor";
        agregarNumeroParte(seleccionado);
    }//GEN-LAST:event_btnProveedorActionPerformed

    private void btnUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUsuarioActionPerformed
        seleccionado = "userid";
        agregarNumeroParte(seleccionado);
    }//GEN-LAST:event_btnUsuarioActionPerformed

    private void Tabla1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Tabla1MouseClicked
        if (Tabla1.getSelectedColumn() == 11) {
            try {
                Connection con = new Conexion().getConexion();
                String sql = "update rollos set activo = ? where IDSMT like ?";
                PreparedStatement pst = con.prepareStatement(sql);
                
                pst.setBoolean(1, (boolean) Tabla1.getValueAt(Tabla1.getSelectedRow(), 11));
                pst.setString(2, (String) Tabla1.getValueAt(Tabla1.getSelectedRow(), 0));
                
                int n = pst.executeUpdate();
                
                if (n < 1) {
                    agregarDatos(seleccionado);
                    JOptionPane.showMessageDialog(this, "Error al actualizar activo", "Error", JOptionPane.ERROR_MESSAGE);
                } else {
                    mensajeOK();
                }
                
            } catch (SQLException e ){
                JOptionPane.showMessageDialog(this, "Error al actualizar activo: " + e, "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_Tabla1MouseClicked


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable Tabla1;
    private javax.swing.JToggleButton btnHoneywell;
    private javax.swing.JToggleButton btnPNProveedor;
    private javax.swing.JToggleButton btnProveedor;
    private javax.swing.JToggleButton btnUsuario;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblDatos;
    private javax.swing.JTextField txtBuscar;
    // End of variables declaration//GEN-END:variables
}
