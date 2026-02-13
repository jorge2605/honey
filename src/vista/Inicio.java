package vista;

import java.awt.Color;
import java.awt.Dimension;
import java.beans.PropertyVetoException;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JInternalFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

public class Inicio extends javax.swing.JFrame {

    private JButton btnSeleccionado;
    private String rutaSeleccionada;
    public String numEmpleado;
    public internal.Inicio inicio;
    public internal.NP NP;
    public internal.Ver ver;
    public internal.Historial historial;
    public internal.Empleados empleados;
    
    public final void limpiar(JButton btnSel, JPanel pnlSel, boolean enter, String ruta) {
        btnInicio.setBackground(Color.white);
        btnInicio.setForeground(Color.black);
        btnInicio.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/inicio_negro.png")));
        btnNP.setBackground(Color.white);
        btnNP.setForeground(Color.black);
        btnNP.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/NP_negro.png")));
        btnVer.setBackground(Color.white);
        btnVer.setForeground(Color.black);
        btnVer.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/ver_negro.png")));
        btnHistorial.setBackground(Color.white);
        btnHistorial.setForeground(Color.black);
        btnHistorial.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/historial_negro.png")));
        btnUsuario.setBackground(Color.white);
        btnUsuario.setForeground(Color.black);
        btnUsuario.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/usuario_negro.png")));
        
        if (enter) {
            btnSel.setBackground(Color.red);
            btnSel.setForeground(Color.white);
            btnSel.setIcon(new javax.swing.ImageIcon(getClass().getResource(ruta)));
        }
        
        if (btnSeleccionado != null) {
            btnSeleccionado.setBackground(new Color(153,0,0));
            btnSeleccionado.setForeground(Color.white);
            btnSeleccionado.setIcon(new javax.swing.ImageIcon(getClass().getResource(rutaSeleccionada)));
        }
    }
    
    public final void agregarPantalla(JInternalFrame c) {
        try {
            jDesktopPane1.add(c);
            c.toFront();
            c.setLocation(jDesktopPane1.getWidth() / 2 - c.getWidth() / 2, jDesktopPane1.getHeight() / 2 - c.getHeight() / 2);
            try{
                c.setMaximum(true);
            }catch(PropertyVetoException e){
                JOptionPane.showMessageDialog(this, "Error al tratar de accedes a la pagina Inicio" + e, "Error", JOptionPane.ERROR_MESSAGE);
            }
            c.setVisible(false);
        } catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
    
    public Inicio(String numEmpleado) {
        initComponents();
        this.numEmpleado = numEmpleado;
        setSize(new Dimension(1100,700));
        setExtendedState(MAXIMIZED_BOTH);
        this.setTitle("SMT Rolls Printer");
        this.setIconImage(new ImageIcon(getClass().getResource("/Img/H.png")).getImage());
        inicio = new internal.Inicio(numEmpleado, lblNombre.getText().replace("Bienvenido ", ""));
        agregarPantalla(inicio);
        NP = new internal.NP(numEmpleado);
        agregarPantalla(NP);
        ver = new internal.Ver(numEmpleado);
        agregarPantalla(ver);
        historial = new internal.Historial(numEmpleado);
        agregarPantalla(historial);
        empleados = new internal.Empleados(numEmpleado);
        agregarPantalla(empleados);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        lblNombre = new javax.swing.JLabel();
        lblId = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        pnlInicio = new javax.swing.JPanel();
        btnInicio = new javax.swing.JButton();
        pnlNP = new javax.swing.JPanel();
        btnNP = new javax.swing.JButton();
        pnlVer = new javax.swing.JPanel();
        btnVer = new javax.swing.JButton();
        pnlHistorial = new javax.swing.JPanel();
        btnHistorial = new javax.swing.JButton();
        pnlUsuario = new javax.swing.JPanel();
        btnUsuario = new javax.swing.JButton();
        btnInicio3 = new javax.swing.JButton();
        jDesktopPane1 = new javax.swing.JDesktopPane();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new java.awt.BorderLayout());

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        java.awt.GridBagLayout jPanel2Layout = new java.awt.GridBagLayout();
        jPanel2Layout.columnWeights = new double[] {0.0, 1.0};
        jPanel2.setLayout(jPanel2Layout);

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/Honeywell-Logo.png"))); // NOI18N
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(0, 10, 0, 10);
        jPanel2.add(jLabel1, gridBagConstraints);

        jLabel2.setFont(new java.awt.Font("Bahnschrift", 1, 48)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(102, 102, 102));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("SMT Rolls Printer");
        jLabel2.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 0;
        jPanel2.add(jLabel2, gridBagConstraints);

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));

        lblNombre.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        lblNombre.setForeground(new java.awt.Color(102, 102, 102));
        lblNombre.setText("Bienvenido Jorge leonel santacruz valenzuela");
        jPanel5.add(lblNombre);

        lblId.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        lblId.setForeground(new java.awt.Color(102, 102, 102));
        lblId.setText("61");
        jPanel5.add(lblId);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.LINE_START;
        gridBagConstraints.insets = new java.awt.Insets(0, 10, 0, 10);
        jPanel2.add(jPanel5, gridBagConstraints);

        jPanel1.add(jPanel2, java.awt.BorderLayout.PAGE_START);

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        java.awt.GridBagLayout jPanel3Layout = new java.awt.GridBagLayout();
        jPanel3Layout.rowWeights = new double[] {1.0};
        jPanel3.setLayout(jPanel3Layout);

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setLayout(new java.awt.GridBagLayout());

        pnlInicio.setBackground(new java.awt.Color(255, 255, 255));
        pnlInicio.setForeground(new java.awt.Color(255, 255, 255));
        pnlInicio.setLayout(new java.awt.BorderLayout());

        btnInicio.setBackground(new java.awt.Color(255, 255, 255));
        btnInicio.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        btnInicio.setForeground(new java.awt.Color(51, 51, 51));
        btnInicio.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/inicio_negro.png"))); // NOI18N
        btnInicio.setFocusPainted(false);
        btnInicio.setHorizontalTextPosition(javax.swing.SwingConstants.RIGHT);
        btnInicio.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnInicioMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnInicioMouseExited(evt);
            }
        });
        btnInicio.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnInicioActionPerformed(evt);
            }
        });
        pnlInicio.add(btnInicio, java.awt.BorderLayout.CENTER);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.ipadx = 10;
        gridBagConstraints.ipady = 10;
        gridBagConstraints.insets = new java.awt.Insets(8, 0, 8, 0);
        jPanel4.add(pnlInicio, gridBagConstraints);

        pnlNP.setBackground(new java.awt.Color(255, 255, 255));
        pnlNP.setForeground(new java.awt.Color(255, 255, 255));
        pnlNP.setLayout(new java.awt.BorderLayout());

        btnNP.setBackground(new java.awt.Color(255, 255, 255));
        btnNP.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        btnNP.setForeground(new java.awt.Color(51, 51, 51));
        btnNP.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/NP_negro.png"))); // NOI18N
        btnNP.setFocusPainted(false);
        btnNP.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnNPMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnNPMouseExited(evt);
            }
        });
        btnNP.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNPActionPerformed(evt);
            }
        });
        pnlNP.add(btnNP, java.awt.BorderLayout.CENTER);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.ipadx = 10;
        gridBagConstraints.ipady = 10;
        gridBagConstraints.insets = new java.awt.Insets(8, 0, 8, 0);
        jPanel4.add(pnlNP, gridBagConstraints);

        pnlVer.setBackground(new java.awt.Color(255, 255, 255));
        pnlVer.setForeground(new java.awt.Color(255, 255, 255));
        pnlVer.setLayout(new java.awt.BorderLayout());

        btnVer.setBackground(new java.awt.Color(255, 255, 255));
        btnVer.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        btnVer.setForeground(new java.awt.Color(51, 51, 51));
        btnVer.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/ver_negro.png"))); // NOI18N
        btnVer.setFocusPainted(false);
        btnVer.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnVerMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnVerMouseExited(evt);
            }
        });
        btnVer.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnVerActionPerformed(evt);
            }
        });
        pnlVer.add(btnVer, java.awt.BorderLayout.CENTER);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.ipadx = 10;
        gridBagConstraints.ipady = 10;
        gridBagConstraints.insets = new java.awt.Insets(8, 0, 8, 0);
        jPanel4.add(pnlVer, gridBagConstraints);

        pnlHistorial.setBackground(new java.awt.Color(255, 255, 255));
        pnlHistorial.setForeground(new java.awt.Color(255, 255, 255));
        pnlHistorial.setLayout(new java.awt.BorderLayout());

        btnHistorial.setBackground(new java.awt.Color(255, 255, 255));
        btnHistorial.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        btnHistorial.setForeground(new java.awt.Color(51, 51, 51));
        btnHistorial.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/historial_negro.png"))); // NOI18N
        btnHistorial.setFocusPainted(false);
        btnHistorial.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnHistorialMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnHistorialMouseExited(evt);
            }
        });
        btnHistorial.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHistorialActionPerformed(evt);
            }
        });
        pnlHistorial.add(btnHistorial, java.awt.BorderLayout.CENTER);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.ipadx = 10;
        gridBagConstraints.ipady = 10;
        gridBagConstraints.insets = new java.awt.Insets(8, 0, 8, 0);
        jPanel4.add(pnlHistorial, gridBagConstraints);

        pnlUsuario.setBackground(new java.awt.Color(255, 255, 255));
        pnlUsuario.setForeground(new java.awt.Color(255, 255, 255));
        pnlUsuario.setLayout(new java.awt.BorderLayout());

        btnUsuario.setBackground(new java.awt.Color(255, 255, 255));
        btnUsuario.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        btnUsuario.setForeground(new java.awt.Color(51, 51, 51));
        btnUsuario.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/usuario_negro.png"))); // NOI18N
        btnUsuario.setFocusPainted(false);
        btnUsuario.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btnUsuarioMouseEntered(evt);
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btnUsuarioMouseExited(evt);
            }
        });
        btnUsuario.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUsuarioActionPerformed(evt);
            }
        });
        pnlUsuario.add(btnUsuario, java.awt.BorderLayout.CENTER);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.ipadx = 10;
        gridBagConstraints.ipady = 10;
        gridBagConstraints.insets = new java.awt.Insets(8, 0, 8, 0);
        jPanel4.add(pnlUsuario, gridBagConstraints);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.anchor = java.awt.GridBagConstraints.PAGE_START;
        gridBagConstraints.insets = new java.awt.Insets(0, 10, 0, 10);
        jPanel3.add(jPanel4, gridBagConstraints);

        btnInicio3.setBackground(new java.awt.Color(153, 0, 0));
        btnInicio3.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        btnInicio3.setForeground(new java.awt.Color(255, 255, 255));
        btnInicio3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/salir.png"))); // NOI18N
        btnInicio3.setFocusPainted(false);
        btnInicio3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnInicio3ActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.ipadx = 18;
        gridBagConstraints.ipady = 10;
        gridBagConstraints.insets = new java.awt.Insets(17, 10, 17, 10);
        jPanel3.add(btnInicio3, gridBagConstraints);

        jPanel1.add(jPanel3, java.awt.BorderLayout.LINE_START);

        jDesktopPane1.setBackground(new java.awt.Color(255, 255, 255));
        jDesktopPane1.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(255, 255, 255), 5));

        javax.swing.GroupLayout jDesktopPane1Layout = new javax.swing.GroupLayout(jDesktopPane1);
        jDesktopPane1.setLayout(jDesktopPane1Layout);
        jDesktopPane1Layout.setHorizontalGroup(
            jDesktopPane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1003, Short.MAX_VALUE)
        );
        jDesktopPane1Layout.setVerticalGroup(
            jDesktopPane1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 475, Short.MAX_VALUE)
        );

        jPanel1.add(jDesktopPane1, java.awt.BorderLayout.CENTER);

        getContentPane().add(jPanel1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnInicioMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnInicioMouseEntered
        limpiar(btnInicio, pnlInicio, true, "/img/inicio_blanco.png");
    }//GEN-LAST:event_btnInicioMouseEntered

    private void btnNPMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnNPMouseEntered
        limpiar(btnNP, pnlNP, true, "/img/NP_blanco.png");
    }//GEN-LAST:event_btnNPMouseEntered

    private void btnVerMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnVerMouseEntered
        limpiar(btnVer, pnlVer, true, "/img/ver_blanco.png");
    }//GEN-LAST:event_btnVerMouseEntered

    private void btnInicioMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnInicioMouseExited
        limpiar(btnInicio, pnlInicio, false, "/img/inicio_blanco.png");
    }//GEN-LAST:event_btnInicioMouseExited

    private void btnNPMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnNPMouseExited
        limpiar(btnNP, pnlNP, false, "/img/NP_blanco.png");
    }//GEN-LAST:event_btnNPMouseExited

    private void btnVerMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnVerMouseExited
        limpiar(btnVer, pnlVer, false, "/img/ver_blanco.png");
    }//GEN-LAST:event_btnVerMouseExited

    private void btnInicioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInicioActionPerformed
        btnSeleccionado = btnInicio;
        rutaSeleccionada = "/img/inicio_blanco.png";
        limpiar(btnInicio, pnlInicio, false, "/img/inicio_blanco.png");
        inicio.agregarNumeroParte();
        inicio.setVisible(true);
        inicio.toFront();
    }//GEN-LAST:event_btnInicioActionPerformed

    private void btnNPActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNPActionPerformed
        btnSeleccionado = btnNP;
        rutaSeleccionada = "/img/NP_blanco.png";
        limpiar(btnNP, pnlNP, false, "/img/NP_blanco.png");
        NP.agregarNumeroParte();
        NP.setVisible(true);
        NP.toFront();
    }//GEN-LAST:event_btnNPActionPerformed

    private void btnVerActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVerActionPerformed
        btnSeleccionado = btnVer;
        rutaSeleccionada = "/img/ver_blanco.png";
        limpiar(btnVer, pnlVer, false, "/img/ver_blanco.png");
        ver.agregarDatos("");
        ver.agregarNumeroParte(ver.seleccionado);
        ver.setVisible(true);
        ver.toFront();
    }//GEN-LAST:event_btnVerActionPerformed

    private void btnHistorialMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnHistorialMouseEntered
        limpiar(btnHistorial, pnlHistorial, true, "/img/historial_blanco.png");
    }//GEN-LAST:event_btnHistorialMouseEntered

    private void btnHistorialMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnHistorialMouseExited
        limpiar(btnHistorial, pnlHistorial, false, "/img/historial_blanco.png");
    }//GEN-LAST:event_btnHistorialMouseExited

    private void btnHistorialActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHistorialActionPerformed
        btnSeleccionado = btnHistorial;
        rutaSeleccionada = "/img/historial_blanco.png";
        limpiar(btnHistorial, pnlHistorial, false, "/img/historial_blanco.png");
        historial.verDatos();
        historial.setVisible(true);
        historial.toFront();
    }//GEN-LAST:event_btnHistorialActionPerformed

    private void btnUsuarioMouseEntered(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnUsuarioMouseEntered
        limpiar(btnUsuario, pnlUsuario, true, "/img/usuario_blanco.png");
    }//GEN-LAST:event_btnUsuarioMouseEntered

    private void btnUsuarioMouseExited(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnUsuarioMouseExited
        limpiar(btnUsuario, pnlUsuario, false, "/img/usuario_blanco.png");
    }//GEN-LAST:event_btnUsuarioMouseExited

    private void btnUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUsuarioActionPerformed
        btnSeleccionado = btnUsuario;
        rutaSeleccionada = "/img/usuario_blanco.png";
        limpiar(btnUsuario, pnlUsuario, false, "/img/usuario_blanco.png");
        empleados.setVisible(true);
        empleados.toFront();
    }//GEN-LAST:event_btnUsuarioActionPerformed

    private void btnInicio3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnInicio3ActionPerformed
        InicioSesion inicio = new InicioSesion();
        inicio.setLocationRelativeTo(null);
        inicio.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnInicio3ActionPerformed

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Inicio("").setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnHistorial;
    private javax.swing.JButton btnInicio;
    private javax.swing.JButton btnInicio3;
    private javax.swing.JButton btnNP;
    private javax.swing.JButton btnUsuario;
    private javax.swing.JButton btnVer;
    private javax.swing.JDesktopPane jDesktopPane1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    public javax.swing.JLabel lblId;
    public javax.swing.JLabel lblNombre;
    public javax.swing.JPanel pnlHistorial;
    private javax.swing.JPanel pnlInicio;
    public javax.swing.JPanel pnlNP;
    public javax.swing.JPanel pnlUsuario;
    public javax.swing.JPanel pnlVer;
    // End of variables declaration//GEN-END:variables
}
