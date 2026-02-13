package internal;

import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.AbstractCellEditor;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.TableCellEditor;

public class VerUsuarios extends javax.swing.JInternalFrame {

    public VerUsuarios() {
        initComponents();
        ((javax.swing.plaf.basic.BasicInternalFrameUI) this.getUI()).setNorthPane(null);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        jPanel1 = new javax.swing.JPanel();

        setBorder(null);

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        java.awt.GridBagLayout jPanel1Layout = new java.awt.GridBagLayout();
        new java.awt.GridBagLayout().columnWeights = new double[] {1.0};
        jPanel1.setLayout(jPanel1Layout);
        getContentPane().add(jPanel1, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel jPanel1;
    // End of variables declaration//GEN-END:variables
}

//class myeditor extends AbstractCellEditor implements TableCellEditor, ActionListener {
//
//    Boolean currentValue;
//    JButton button;
//    InventarioNew cxp;
//    protected static final String EDIT = "edit";
//    private JTable tabla1;
//    int seleccionado;
//
//    public myeditor(JTable jTable1, InventarioNew cxp, int sel) {
//        button = new JButton();
//        button.setActionCommand(EDIT);
//        button.addActionListener(this);
//        button.setBorderPainted(false);
//        this.tabla1 = jTable1;
//        this.cxp = cxp;
//        seleccionado = sel;
//    }
//
//    public void actionPerformed(ActionEvent e) {
//        JFrame f = (JFrame) JOptionPane.getFrameForComponent(cxp);
//        infoInventario info = new infoInventario(f,true,cxp.proyectos);
//        info.setLocationRelativeTo(cxp);
//        switch (seleccionado) {
//            case 1:
//                info.lblTitulo.setText("Salida");
//                break;
//            case 2:
//                info.lblTitulo.setText("Entrada");
//                info.lblCantidad.setText("Cantidad a ingresar:");
//                break;
//            case 3:
//                info.lblTitulo.setText("Actualizar");
//                info.lblCantidad.setText("Cantidad:");
//                break;
//            default:
//                break;
//        }
//        info.txtAlmacenista.setText(cxp.txtAlmacenista.getText());
//        info.txtEmpleado.setText(cxp.txtRequisitor.getText());
//        int row = cxp.Tabla1.getSelectedRow();
//        info.txtCodigo.setText(cxp.Tabla1.getValueAt(row, 0).toString());
//        info.txtDescripcion.setText(cxp.Tabla1.getValueAt(row, 1).toString());
//        info.txtCantStock.setText(cxp.Tabla1.getValueAt(row, 2).toString());
//        info.txtProyecto.setText(cxp.txtProyecto.getText());
//        info.btnGuardar.addActionListener(cxp);
//        info.addPrecio(cxp.Tabla1.getValueAt(row, 0).toString());
//        if(cxp.txtProyecto.getText().equals("")){
//            info.txtProyecto.setEnabled(true);
//            info.txtEmpleado.setEnabled(true);
//        }
//        info.setVisible(true);
//        fireEditingStopped();
//    }
//
//    //Implement the one CellEditor method that AbstractCellEditor doesn't.
//    public Object getCellEditorValue() {
//        return currentValue;
//    }
//
//    //Implement the one method defined by TableCellEditor.
//    public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
//            currentValue = (Boolean) value;
//            return button;
//    }
//}