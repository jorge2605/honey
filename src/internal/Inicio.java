package internal;

import Conexiones.Conexion;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Image;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.pdf.Barcode128;
import com.itextpdf.text.pdf.PdfContentByte;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import com.mxrck.autocompleter.TextAutoCompleter;
import controlador.CrearPackagingXML;
import controlador.Imprimir;
import controlador.SoloNumeros;
import java.awt.Color;
import java.awt.Desktop;
import java.awt.event.ActionEvent;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Date;
import java.util.Stack;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.text.AbstractDocument;

public final class Inicio extends javax.swing.JInternalFrame {

    public String numEmpleado;
    public String nomEmpleado;
    public TextAutoCompleter au;
    public Stack<JButton> btnSeleccion;
    public String seleccionado;

    public final void agregarNumeroParte() {
        try {
            if (au != null) {
                au.removeAllItems();
            }
            au = new TextAutoCompleter(txtParte);
            Connection con = new Conexion().getConexion();
            Statement st = con.createStatement();
            String sql = "select distinct(PNProveedor) from rollos where activo like 1 order by PNProveedor asc";
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                au.addItem(rs.getString("PNProveedor"));
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al agregar los numeros de parte: " + e, "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public final void limpiarFormulario() {
        lblDescripcion.setText("");
        lblHoras.setText("");
        lblId.setText("");
        lblLocalidad.setText("");
        lblNivel.setText("");
        lblPNH.setText("");
        lblPNP.setText("");
    }

    public final void verNP(String parte) {
        try {
            Connection con = new Conexion().getConexion();
            Statement st = con.createStatement();
            String sql = "select * from rollos where PNProveedor like '" + (parte == null ? txtParte.getText() + "'" : lblPNP.getText() + "' and PNHoneywell like '" + parte + "'") + " and activo like 1";
            ResultSet rs = st.executeQuery(sql);
            while (rs.next()) {
                lblPNH.setText(rs.getString("PNHoneywell"));
                lblPNP.setText(rs.getString("PNProveedor"));
                lblDescripcion.setText(rs.getString("Descripcion"));
                lblHoras.setText(rs.getString("HorasVida"));
                lblId.setText(rs.getString("IDSMT"));
                lblLocalidad.setText(rs.getString("LocalidadPiso"));
                lblNivel.setText(rs.getString("Nivel"));
            }
            txtParte.setText("");
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al ver numero de parte: " + e, "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public String obtenerID(String numEmpleado) {
        try {
            Connection con = new Conexion().getConexion();
            Statement st = con.createStatement();
            String sql = "select * from operator where EID_Operator like '" + numEmpleado + "'";
            ResultSet rs = st.executeQuery(sql);
            if (rs.next()) {
                return rs.getString("ID_Operator");
            } else {
                return null;
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al obtener ID: " + e, "Error", JOptionPane.ERROR_MESSAGE);
        }
        return null;
    }

    public final void guardarHistorial() {
        try {
            Connection con = new Conexion().getConexion();
            String sql = "insert into history (IDSMT, Date, IDOperator, QuantityRoll, QuantityPrinted) values (?,?,?,?,?)";
            PreparedStatement pst = con.prepareStatement(sql);

            Date d = new Date();
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

            pst.setString(1, lblId.getText());
            pst.setString(2, sdf.format(d));
            pst.setString(3, numEmpleado);
            pst.setString(4, txtRollo.getText());
            pst.setString(5, txtImprimir.getText());

            int n = pst.executeUpdate();
            if (n < 1) {
                JOptionPane.showMessageDialog(this, "No se guardaron los datos", "Error", JOptionPane.ERROR_MESSAGE);
            }

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al guardar historial: " + e, "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public final void imprimir(String hpn, String cantidad, String desc, String mpn) {
        try {
            Document document = new Document(new Rectangle(400, 210));
            PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream("impresion.pdf"));
            document.open();

            PdfContentByte canvas = writer.getDirectContent();

            float x = 20;
            float y = 20;
            float width = 360;
            float height = 180;
            float radius = 20f;

            canvas.setLineWidth(3f);
            canvas.roundRectangle(x, y, width, height, radius);
            canvas.stroke();

            Font bold = new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD);
            Font normal = new Font(Font.FontFamily.HELVETICA, 10, Font.NORMAL);

            PdfPTable table = new PdfPTable(2);
            table.setTotalWidth(340);
            table.setLockedWidth(true);
            table.setWidths(new float[]{3, 1});
            table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);

            //--------------------------------HPN------------------------------
            PdfPTable hpnTable = new PdfPTable(2);
            hpnTable.setWidths(new float[]{1, 5});
            hpnTable.getDefaultCell().setBorder(PdfPCell.NO_BORDER);

            hpnTable.addCell(new Phrase("HPN", bold));

            Barcode128 bcHPN = new Barcode128();
            bcHPN.setCode(hpn);
            Image imgHPN = bcHPN.createImageWithBarcode(canvas, null, null);
            imgHPN.scalePercent(150);

            PdfPCell bcCell = new PdfPCell(imgHPN);
            bcCell.setBorder(PdfPCell.NO_BORDER);
            bcCell.setHorizontalAlignment(Element.ALIGN_CENTER);
            hpnTable.addCell(bcCell);

            PdfPCell hpnCell = new PdfPCell(hpnTable);
            hpnCell.setBorder(PdfPCell.BOTTOM);
            hpnCell.setColspan(2);
            table.addCell(hpnCell);

            //--------------------------------QTY------------------------------
            PdfPTable qtyTable = new PdfPTable(2);
            qtyTable.setWidths(new float[]{3, 1});
            qtyTable.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
            qtyTable.addCell(new Phrase("QTY", bold));

            Barcode128 bcQty = new Barcode128();
            bcQty.setCode(cantidad);
            Image imgQty = bcQty.createImageWithBarcode(canvas, null, null);
            imgQty.scalePercent(65);

            qtyTable.addCell(imgQty);

            PdfPCell qtyCell = new PdfPCell(qtyTable);
            qtyCell.setBorder(PdfPCell.BOTTOM | PdfPCell.RIGHT);
            table.addCell(qtyCell);

            //------------------------------DATE--------------------------------
            PdfPTable dateTable = new PdfPTable(2);
            dateTable.getDefaultCell().setBorder(PdfPCell.NO_BORDER);

            PdfPCell dateCell = new PdfPCell(new Phrase("DATE", bold));
            dateCell.setRotation(90);
            dateCell.setBorder(0);
            dateCell.setHorizontalAlignment(Element.ALIGN_CENTER);
            dateCell.setVerticalAlignment(Element.ALIGN_MIDDLE);
            dateTable.addCell(dateCell);

            Date d = new Date();
            SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
            PdfPCell dateTimeCell = new PdfPCell(new Phrase(sdf.format(d), normal));
            dateTimeCell.setRotation(90);
            dateTimeCell.setBorder(0);
            dateTimeCell.setHorizontalAlignment(Element.ALIGN_CENTER);
            dateTimeCell.setVerticalAlignment(Element.ALIGN_MIDDLE);
            dateTable.addCell(dateTimeCell);

            PdfPCell dateCellTable = new PdfPCell(dateTable);
            dateCellTable.setRowspan(2);
            dateCellTable.setBorder(PdfPCell.LEFT);
            table.addCell(dateCellTable);

            //-----------------------------DESC---------------------------------
            PdfPCell descCell = new PdfPCell(new Phrase("DESC " + desc, bold));
            descCell.setBorder(PdfPCell.BOTTOM);
            descCell.setColspan(2);
            table.addCell(descCell);

            //--------------------------------MPN------------------------------
            Barcode128 bcMPN = new Barcode128();
            bcMPN.setCode(mpn);
            Image imgMPN = bcMPN.createImageWithBarcode(canvas, null, null);
            imgMPN.scalePercent(30);

            PdfPTable mpnTable = new PdfPTable(2);
            mpnTable.setWidths(new float[]{2, 1});
            mpnTable.getDefaultCell().setBorder(PdfPCell.NO_BORDER);
            mpnTable.addCell(new Phrase("MPN", bold));
            mpnTable.addCell(imgMPN);

            PdfPCell mpnCell = new PdfPCell(mpnTable);
            mpnCell.setBorder(PdfPCell.NO_BORDER);
            mpnCell.setColspan(2);
            table.addCell(mpnCell);

            table.writeSelectedRows(0, -1, x + 10, y + height - 10, canvas);

            document.close();
            Desktop.getDesktop().open(new File("impresion.pdf"));
            guardarHistorial();
        } catch (FileNotFoundException | DocumentException ex) {
            Logger.getLogger(Inicio.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(this, "Error al crear etiqueta de impresion", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (IOException ex) {
            Logger.getLogger(Inicio.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public final void imprimirV2(String hpn, String cantidad, String desc, String mpn, String usuario) {
        try {
            Document document = new Document(new Rectangle(216, 144));
            PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream("impresion.pdf"));
            document.open();

            PdfContentByte canvas = writer.getDirectContent();

            float x = 6;
            float y = 6;
            float width = 204;
            float height = 132;
            float radius = 18f;

            canvas.setLineWidth(2.5f);
            canvas.roundRectangle(x, y, width, height, radius);
            canvas.stroke();

            Font bold = new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD);
            Font normal = new Font(Font.FontFamily.HELVETICA, 10, Font.NORMAL);
            Font user = new Font(Font.FontFamily.HELVETICA, 5, Font.NORMAL);

            PdfPTable table = new PdfPTable(2);
            table.setTotalWidth(190);
            table.setLockedWidth(true);
            table.setWidths(new float[]{168f, 22f});
            table.getDefaultCell().setBorder(PdfPCell.NO_BORDER);

            //--------------------------------HPN------------------------------
            PdfPTable hpnTable = new PdfPTable(2);
            hpnTable.setWidths(new float[]{28f, 140f});
            hpnTable.getDefaultCell().setBorder(PdfPCell.NO_BORDER);

            hpnTable.addCell(new Phrase("HPN", bold));

            Barcode128 bcHPN = new Barcode128();
            bcHPN.setCode(hpn);
            Image imgHPN = bcHPN.createImageWithBarcode(canvas, null, null);
            imgHPN.scalePercent(100);

            PdfPCell hpnBarcodeCell = new PdfPCell(imgHPN);
            hpnBarcodeCell.setBorder(0);
            hpnBarcodeCell.setHorizontalAlignment(Element.ALIGN_CENTER);
            hpnTable.addCell(hpnBarcodeCell);

            PdfPCell hpnCell = new PdfPCell(hpnTable);
            hpnCell.setColspan(2);
            hpnCell.setBorder(PdfPCell.BOTTOM);
            table.addCell(hpnCell);

            //--------------------------------QTY------------------------------
            PdfPTable qtyTable = new PdfPTable(2);
            qtyTable.setWidths(new float[]{110f, 40f});
            qtyTable.getDefaultCell().setBorder(0);

            qtyTable.addCell(new Phrase("QTY", bold));

            Barcode128 bcQty = new Barcode128();
            bcQty.setCode(cantidad);
            Image imgQty = bcQty.createImageWithBarcode(canvas, null, null);
            imgQty.scalePercent(20);

            qtyTable.addCell(imgQty);

            PdfPCell qtyCell = new PdfPCell(qtyTable);
            qtyCell.setBorder(PdfPCell.BOTTOM | PdfPCell.RIGHT);
            table.addCell(qtyCell);

            //------------------------------DATE--------------------------------
            PdfPTable tabDate = new PdfPTable(2);
            tabDate.getDefaultCell().setBorder(0);

            PdfPCell dateCell = new PdfPCell(new Phrase(new SimpleDateFormat("dd-MM-yyyy").format(new Date()), user));
            dateCell.setRotation(90);
            dateCell.setBorder(0);
            dateCell.setHorizontalAlignment(Element.ALIGN_CENTER);
            dateCell.setVerticalAlignment(Element.ALIGN_MIDDLE);
            tabDate.addCell(dateCell);

            PdfPCell userCell = new PdfPCell(new Phrase(usuario, user));
            userCell.setRotation(90);
            userCell.setBorder(0);
            userCell.setHorizontalAlignment(Element.ALIGN_CENTER);
            userCell.setVerticalAlignment(Element.ALIGN_MIDDLE);
            tabDate.addCell(userCell);

            PdfPCell datCell = new PdfPCell(tabDate);
            datCell.setRowspan(3);
            datCell.setBorder(PdfPCell.LEFT | PdfPCell.TOP);

            table.addCell(datCell);

            //-----------------------------DESC---------------------------------
            PdfPCell descCell = new PdfPCell(new Phrase("DESC  " + desc, normal));
            descCell.setBorder(PdfPCell.BOTTOM | PdfPCell.RIGHT);
            table.addCell(descCell);

            //--------------------------------MPN------------------------------
            Barcode128 bcMPN = new Barcode128();
            bcMPN.setCode(mpn);
            Image imgMPN = bcMPN.createImageWithBarcode(canvas, null, null);
            imgMPN.scalePercent(35);

            PdfPTable mpnTable = new PdfPTable(2);
            mpnTable.setWidths(new float[]{30f, 120f});
            mpnTable.getDefaultCell().setBorder(0);

            mpnTable.addCell(new Phrase("MPN", bold));
            mpnTable.addCell(imgMPN);

            PdfPCell mpnCell = new PdfPCell(mpnTable);
            mpnCell.setBorder(PdfPCell.RIGHT);
            table.addCell(mpnCell);

            table.writeSelectedRows(0, -1, x + 6, y + height - 6, canvas);

            document.close();
            Desktop.getDesktop().open(new File("impresion.pdf"));
            guardarHistorial();
        } catch (FileNotFoundException | DocumentException ex) {
            Logger.getLogger(Inicio.class.getName()).log(Level.SEVERE, null, ex);
            JOptionPane.showMessageDialog(this, "Error al crear etiqueta de impresion", "Error", JOptionPane.ERROR_MESSAGE);
        } catch (IOException ex) {
            Logger.getLogger(Inicio.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public final void buscarInformacionParte(String parte) {
        try {
            Connection con = new Conexion().getConexion();
            Statement st = con.createStatement();
            String sql = "select * from  "
                    + "history as his "
                    + "inner join rollos as rol on his.IDSMT = rol.IDSMT "
                    + "where PNProveedor like '" + (parte == null ? lblPNP.getText() + "'" : lblPNP.getText() + "' and PNHoneywell like '" + parte + "'");
            ResultSet rs = st.executeQuery(sql);
            String fecha = "";
            while (rs.next()) {
                fecha = rs.getString("date");
            }
            if (!fecha.equals("")) {
                LocalDate fec = LocalDate.parse(fecha);
                LocalDate now = LocalDate.now();
                long dias = ChronoUnit.DAYS.between(fec, now);
                pnlParte.setVisible(true);
                lblFecha.setText(fecha + " (" + dias + " dias)");
                lblParte.setText(lblPNP.getText());
            } else {
                pnlParte.setVisible(false);
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al buscar informacion de numero de parte: " + e, "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public void cambiarColorBotones() {
        for (JButton btnSeleccion1 : btnSeleccion) {
            btnSeleccion1.setBackground(Color.white);
        }
        (btnSeleccion.get(Integer.parseInt(seleccionado))).setBackground(Color.green);
    }

    public final void crearComponente(String parte, int y, int x) throws SQLException {
        JButton boton = new javax.swing.JButton();
        boton.setBackground(new java.awt.Color(255, 255, 255));
        boton.setText(parte);
        boton.setName(String.valueOf(x));
        boton.addActionListener((ActionEvent e) -> {
            seleccionado = boton.getName();
            cambiarColorBotones();
            verNP(parte);
            buscarInformacionParte(parte);
        });
        java.awt.GridBagConstraints gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = y;
        gridBagConstraints.ipadx = 60;
        gridBagConstraints.ipady = 15;
        gridBagConstraints.insets = new java.awt.Insets(15, 15, 15, 15);
        btnSeleccion.add(boton);
        pnlComponentes.add(btnSeleccion.lastElement(), gridBagConstraints);
    }

    public final void limpiarPnale() {
        pnlComponentes.removeAll();
        revalidate();
        repaint();
    }

    public final void buscarPartes(String parte) {
        try {
            limpiarPnale();
            btnSeleccion = new Stack<>();
            Connection con = new Conexion().getConexion();
            Statement st = con.createStatement();
            String sql = "select * from rollos where PNProveedor like '" + parte + "'";
            ResultSet rs = st.executeQuery(sql);
            int y = 0;
            int x = 0;
            while (rs.next()) {
                crearComponente(rs.getString("PNHoneywell"), y, x);
                seleccionado = String.valueOf(x);
                cambiarColorBotones();
                y++;
                x++;
                if (y == 3) {
                    y = 0;
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al buscar numeros de parte honeywell: " + e, "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public String ultimoRolloUnico(String parteHon, Imprimir imprimir) {
        try {
            Connection con = new Conexion().getConexion();
            Statement st = con.createStatement();
            String sql = ""
                    + "select rol.PNHoneywell, rol.IDSMT, count(*) as cont "
                    + "from rollos as rol "
                    + "inner join rollosunicos as uni on rol.idsmt = uni.idsmt "
                    + "where rol.PNHoneywell like '" + parteHon + "' "
                    + "group by rol.IDSMT, rol.PNHoneywell";
            ResultSet rs = st.executeQuery(sql);
            int cont = 0;
            while (rs.next()) {
                cont = rs.getInt("cont");
            }
            imprimir.imprimirEtiqueta(parteHon + "-" + cont, txtRollo.getText(), lblDescripcion.getText(), lblPNP.getText(), this.nomEmpleado);

            String sql2 = "insert into RollosUnicos (IDSMT, Fecha, IDOperator) values(?,?,?)";
            PreparedStatement pst = con.prepareStatement(sql2);

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date d = new Date();

            pst.setString(1, lblId.getText());
            pst.setString(2, sdf.format(d));
            pst.setString(3, numEmpleado);

            int n = pst.executeUpdate();
            if (n < 1) {
                JOptionPane.showMessageDialog(this, "Error al guardar etiqueta", "Error", JOptionPane.ERROR_MESSAGE);
            }
            return parteHon + "-" + cont;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Error al buscar rollo unico: " + e, "Error", JOptionPane.ERROR_MESSAGE);
        }
        return null;
    }

    public Inicio(String numEmpleado, String nomEmpleado) {
        initComponents();
        this.numEmpleado = obtenerID(numEmpleado);
        this.nomEmpleado = nomEmpleado;
        agregarNumeroParte();
        pnlParte.setVisible(false);
        ((AbstractDocument) txtImprimir.getDocument()).setDocumentFilter(new SoloNumeros());
        ((AbstractDocument) txtRollo.getDocument()).setDocumentFilter(new SoloNumeros());
        ((javax.swing.plaf.basic.BasicInternalFrameUI) this.getUI()).setNorthPane(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        jPanel1 = new javax.swing.JPanel();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtParte = new javax.swing.JTextField();
        jPanel3 = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jPanel4 = new javax.swing.JPanel();
        jPanel5 = new javax.swing.JPanel();
        pnlInfo = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        pnlComponentes = new javax.swing.JPanel();
        pnlParte = new javax.swing.JPanel();
        jLabel9 = new javax.swing.JLabel();
        lblParte = new javax.swing.JLabel();
        lblFecha = new javax.swing.JLabel();
        jPanel6 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        lblPNH = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        lblPNP = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        lblDescripcion = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        lblLocalidad = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        lblNivel = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        lblHoras = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        lblId = new javax.swing.JLabel();
        jPanel7 = new javax.swing.JPanel();
        jLabel16 = new javax.swing.JLabel();
        jLabel17 = new javax.swing.JLabel();
        txtRollo = new javax.swing.JTextField();
        txtImprimir = new javax.swing.JTextField();

        setBorder(null);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new java.awt.BorderLayout());

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        java.awt.GridBagLayout jPanel2Layout = new java.awt.GridBagLayout();
        jPanel2Layout.columnWeights = new double[] {1.0};
        jPanel2.setLayout(jPanel2Layout);

        jLabel1.setFont(new java.awt.Font("Bahnschrift", 1, 14)); // NOI18N
        jLabel1.setText("Insertar numero de parte proveedor");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.insets = new java.awt.Insets(5, 0, 5, 0);
        jPanel2.add(jLabel1, gridBagConstraints);

        txtParte.setFont(new java.awt.Font("Bahnschrift", 0, 18)); // NOI18N
        txtParte.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtParteActionPerformed(evt);
            }
        });
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.ipadx = 450;
        gridBagConstraints.insets = new java.awt.Insets(5, 0, 5, 0);
        jPanel2.add(txtParte, gridBagConstraints);

        jPanel1.add(jPanel2, java.awt.BorderLayout.PAGE_START);

        jPanel3.setBackground(new java.awt.Color(250, 250, 250));
        jPanel3.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 100, 10));

        jButton1.setBackground(new java.awt.Color(102, 153, 255));
        jButton1.setFont(new java.awt.Font("Bahnschrift", 1, 24)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/img/impresora.png"))); // NOI18N
        jButton1.setText(" Imprimir");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel3.add(jButton1);

        jButton3.setBackground(new java.awt.Color(255, 102, 102));
        jButton3.setFont(new java.awt.Font("Bahnschrift", 1, 24)); // NOI18N
        jButton3.setForeground(new java.awt.Color(255, 255, 255));
        jButton3.setText("Cancelar");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel3.add(jButton3);

        jPanel1.add(jPanel3, java.awt.BorderLayout.PAGE_END);

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setLayout(new java.awt.GridLayout(2, 0));

        jPanel5.setBackground(new java.awt.Color(255, 255, 255));
        jPanel5.setLayout(new java.awt.BorderLayout());

        pnlInfo.setBackground(new java.awt.Color(255, 255, 255));
        java.awt.GridBagLayout pnlInfoLayout = new java.awt.GridBagLayout();
        pnlInfoLayout.columnWeights = new double[] {1.0};
        pnlInfoLayout.rowWeights = new double[] {1.0};
        pnlInfo.setLayout(pnlInfoLayout);

        jScrollPane1.setBorder(null);

        pnlComponentes.setBackground(new java.awt.Color(255, 255, 255));
        pnlComponentes.setLayout(new java.awt.GridBagLayout());
        jScrollPane1.setViewportView(pnlComponentes);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        pnlInfo.add(jScrollPane1, gridBagConstraints);

        pnlParte.setBackground(new java.awt.Color(255, 255, 255));
        pnlParte.setLayout(new java.awt.GridBagLayout());

        jLabel9.setBackground(new java.awt.Color(153, 153, 153));
        jLabel9.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(153, 153, 153));
        jLabel9.setText("Ultima impresion de etiqueta con numero de parte");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.insets = new java.awt.Insets(5, 0, 5, 0);
        pnlParte.add(jLabel9, gridBagConstraints);

        lblParte.setBackground(new java.awt.Color(153, 153, 153));
        lblParte.setFont(new java.awt.Font("Arial", 1, 36)); // NOI18N
        lblParte.setForeground(new java.awt.Color(51, 51, 51));
        lblParte.setText("45055205");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.insets = new java.awt.Insets(5, 0, 5, 0);
        pnlParte.add(lblParte, gridBagConstraints);

        lblFecha.setBackground(new java.awt.Color(153, 153, 153));
        lblFecha.setFont(new java.awt.Font("Arial", 1, 24)); // NOI18N
        lblFecha.setForeground(new java.awt.Color(153, 153, 153));
        lblFecha.setText("2025-05-25");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.insets = new java.awt.Insets(5, 0, 5, 0);
        pnlParte.add(lblFecha, gridBagConstraints);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        pnlInfo.add(pnlParte, gridBagConstraints);

        jPanel5.add(pnlInfo, java.awt.BorderLayout.CENTER);

        jPanel4.add(jPanel5);

        jPanel6.setBackground(new java.awt.Color(255, 255, 255));
        java.awt.GridBagLayout jPanel6Layout = new java.awt.GridBagLayout();
        jPanel6Layout.columnWeights = new double[] {0.0, 0.0};
        jPanel6.setLayout(jPanel6Layout);

        jLabel2.setBackground(new java.awt.Color(51, 51, 51));
        jLabel2.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(51, 51, 51));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Numero de parte Honeywell");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.LINE_START;
        jPanel6.add(jLabel2, gridBagConstraints);

        lblPNH.setBackground(new java.awt.Color(51, 51, 51));
        lblPNH.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        lblPNH.setForeground(new java.awt.Color(51, 51, 51));
        lblPNH.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.LINE_START;
        gridBagConstraints.insets = new java.awt.Insets(0, 30, 0, 30);
        jPanel6.add(lblPNH, gridBagConstraints);

        jLabel3.setBackground(new java.awt.Color(51, 51, 51));
        jLabel3.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(51, 51, 51));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("Numero de parte Manufacturero");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.LINE_START;
        jPanel6.add(jLabel3, gridBagConstraints);

        lblPNP.setBackground(new java.awt.Color(51, 51, 51));
        lblPNP.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        lblPNP.setForeground(new java.awt.Color(51, 51, 51));
        lblPNP.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.LINE_START;
        gridBagConstraints.insets = new java.awt.Insets(0, 30, 0, 30);
        jPanel6.add(lblPNP, gridBagConstraints);

        jLabel4.setBackground(new java.awt.Color(51, 51, 51));
        jLabel4.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(51, 51, 51));
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel4.setText("Descripcion");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.LINE_START;
        jPanel6.add(jLabel4, gridBagConstraints);

        lblDescripcion.setBackground(new java.awt.Color(51, 51, 51));
        lblDescripcion.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        lblDescripcion.setForeground(new java.awt.Color(51, 51, 51));
        lblDescripcion.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.LINE_START;
        gridBagConstraints.insets = new java.awt.Insets(0, 30, 0, 30);
        jPanel6.add(lblDescripcion, gridBagConstraints);

        jLabel5.setBackground(new java.awt.Color(51, 51, 51));
        jLabel5.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(51, 51, 51));
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel5.setText("Localidad");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.LINE_START;
        jPanel6.add(jLabel5, gridBagConstraints);

        lblLocalidad.setBackground(new java.awt.Color(51, 51, 51));
        lblLocalidad.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        lblLocalidad.setForeground(new java.awt.Color(51, 51, 51));
        lblLocalidad.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.LINE_START;
        gridBagConstraints.insets = new java.awt.Insets(0, 30, 0, 30);
        jPanel6.add(lblLocalidad, gridBagConstraints);

        jLabel6.setBackground(new java.awt.Color(51, 51, 51));
        jLabel6.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(51, 51, 51));
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setText("Nivel MSD");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.LINE_START;
        gridBagConstraints.insets = new java.awt.Insets(0, 30, 0, 30);
        jPanel6.add(jLabel6, gridBagConstraints);

        lblNivel.setBackground(new java.awt.Color(51, 51, 51));
        lblNivel.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        lblNivel.setForeground(new java.awt.Color(51, 51, 51));
        lblNivel.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.LINE_START;
        gridBagConstraints.insets = new java.awt.Insets(0, 30, 0, 30);
        jPanel6.add(lblNivel, gridBagConstraints);

        jLabel7.setBackground(new java.awt.Color(51, 51, 51));
        jLabel7.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(51, 51, 51));
        jLabel7.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel7.setText("Horas de vida");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.LINE_START;
        gridBagConstraints.insets = new java.awt.Insets(0, 30, 0, 30);
        jPanel6.add(jLabel7, gridBagConstraints);

        lblHoras.setBackground(new java.awt.Color(51, 51, 51));
        lblHoras.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        lblHoras.setForeground(new java.awt.Color(51, 51, 51));
        lblHoras.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.LINE_START;
        gridBagConstraints.insets = new java.awt.Insets(0, 30, 0, 30);
        jPanel6.add(lblHoras, gridBagConstraints);

        jLabel8.setBackground(new java.awt.Color(51, 51, 51));
        jLabel8.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(51, 51, 51));
        jLabel8.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel8.setText("Id Rollo");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.LINE_START;
        gridBagConstraints.insets = new java.awt.Insets(0, 30, 0, 30);
        jPanel6.add(jLabel8, gridBagConstraints);

        lblId.setBackground(new java.awt.Color(51, 51, 51));
        lblId.setFont(new java.awt.Font("Bahnschrift", 0, 14)); // NOI18N
        lblId.setForeground(new java.awt.Color(51, 51, 51));
        lblId.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.LINE_START;
        gridBagConstraints.insets = new java.awt.Insets(0, 30, 0, 30);
        jPanel6.add(lblId, gridBagConstraints);

        jPanel7.setBackground(new java.awt.Color(255, 255, 255));
        jPanel7.setLayout(new java.awt.GridBagLayout());

        jLabel16.setFont(new java.awt.Font("Bahnschrift", 1, 18)); // NOI18N
        jLabel16.setForeground(new java.awt.Color(51, 51, 51));
        jLabel16.setText("Cantidad rollo");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.insets = new java.awt.Insets(7, 10, 7, 10);
        jPanel7.add(jLabel16, gridBagConstraints);

        jLabel17.setFont(new java.awt.Font("Bahnschrift", 1, 18)); // NOI18N
        jLabel17.setForeground(new java.awt.Color(51, 51, 51));
        jLabel17.setText("Cantidad para imprimir");
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.insets = new java.awt.Insets(7, 10, 7, 10);
        jPanel7.add(jLabel17, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(0, 12, 0, 12);
        jPanel7.add(txtRollo, gridBagConstraints);
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 1;
        gridBagConstraints.gridy = 1;
        gridBagConstraints.fill = java.awt.GridBagConstraints.HORIZONTAL;
        gridBagConstraints.insets = new java.awt.Insets(0, 12, 0, 12);
        jPanel7.add(txtImprimir, gridBagConstraints);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridwidth = 2;
        gridBagConstraints.fill = java.awt.GridBagConstraints.BOTH;
        jPanel6.add(jPanel7, gridBagConstraints);

        jPanel4.add(jPanel6);

        jPanel1.add(jPanel4, java.awt.BorderLayout.CENTER);

        getContentPane().add(jPanel1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        if (lblId.getText().equals("")) {
            JOptionPane.showMessageDialog(this, "Debes seleccionar un numero de parte", "Advertencia", JOptionPane.WARNING_MESSAGE);
        } else if (txtImprimir.getText().equals("")) {
            JOptionPane.showMessageDialog(this, "Debes ingresar la cantidad a imprimir", "Advertencia", JOptionPane.WARNING_MESSAGE);
        } else if (txtRollo.getText().equals("")) {
            JOptionPane.showMessageDialog(this, "Debes ingresar la cantidad de piezas", "Advertencia", JOptionPane.WARNING_MESSAGE);
        } else {
            try {
                Imprimir imprimir = new Imprimir();
                CrearPackagingXML crear = new CrearPackagingXML();
                int numImmpresiones = Integer.parseInt(txtImprimir.getText());
                for (int i = 0; i < numImmpresiones; i++) {
                    String parte = btnSeleccion.get(Integer.parseInt(seleccionado)).getText();
                    String rolUnico = ultimoRolloUnico(parte, imprimir);
                    crear.crearXml(rolUnico, parte, txtRollo.getText());
                }
                guardarHistorial();
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Error al enviar etiquetas a impresion: " + e, "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        limpiarFormulario();
    }//GEN-LAST:event_jButton3ActionPerformed

    private void txtParteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtParteActionPerformed
        verNP(null);
        buscarInformacionParte(null);
        buscarPartes(lblPNP.getText());
    }//GEN-LAST:event_txtParteActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel16;
    private javax.swing.JLabel jLabel17;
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
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblDescripcion;
    private javax.swing.JLabel lblFecha;
    private javax.swing.JLabel lblHoras;
    private javax.swing.JLabel lblId;
    private javax.swing.JLabel lblLocalidad;
    private javax.swing.JLabel lblNivel;
    private javax.swing.JLabel lblPNH;
    private javax.swing.JLabel lblPNP;
    private javax.swing.JLabel lblParte;
    private javax.swing.JPanel pnlComponentes;
    private javax.swing.JPanel pnlInfo;
    private javax.swing.JPanel pnlParte;
    private javax.swing.JTextField txtImprimir;
    private javax.swing.JTextField txtParte;
    private javax.swing.JTextField txtRollo;
    // End of variables declaration//GEN-END:variables
}
