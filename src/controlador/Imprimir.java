package controlador;

import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.print.Doc;
import javax.print.DocFlavor;
import javax.print.DocPrintJob;
import javax.print.PrintException;
import javax.print.PrintService;
import javax.print.PrintServiceLookup;
import javax.print.SimpleDoc;
import javax.swing.JOptionPane;

public class Imprimir {

    private final String PRINTER_NAME = "Intermec PM43 (300 dpi)";

    public void imprimirEtiqueta(String hpn, String cantidad, String desc, String mpn, String usuario) {
        String fecha = new SimpleDateFormat("dd-MM-yyyy").format(new Date());

        String zpl = """
^XA
^PW600
^LL900
^LH0,0

^CI28

^FO10,10^GB580,880,6^FS

^FO10,10^GB180,770,6^FS
^FO185,10^GB57,770,6^FS
^FO236,10^GB110,770,6^FS
^FO340,10^GB250,880,6^FS

^FO60,60^A0R,40,40^FDMPN^FS
^FO60,200^BCR,80,Y,N^FD%s^FS

^FO195,60^A0R,20,20^FDDESC:^FS
^FO195,120^A0R,20,20^FD%s^FS

^FO270,60^A0R,40,40^FDQTY^FS
^FO270,180^BCR,60,Y,N^FD%s^FS

^FO440,60^A0R,40,40^FDHPN^FS
^FO400,140^BCR,150,Y,N^FD%s^FS


^FO100,800^A0N,30,30^FD%s^FS
^FO10,840^FB350,1,0,C,0^A0N,25,25^FDUser: %s^FS

^XZ
                     """.formatted(mpn, desc, cantidad, hpn, fecha, usuario);
        System.out.println(zpl);
//        enviarAZebra(PRINTER_NAME, zpl);
    }

    // ENVÍO A IMPRESORA
    private static boolean enviarAZebra(String printerName, String zpl) {

        try {
            PrintService[] services
                    = PrintServiceLookup.lookupPrintServices(null, null);

            PrintService printer = null;

            for (PrintService ps : services) {
                if (ps.getName().equalsIgnoreCase(printerName)) {
                    printer = ps;
                    break;
                }
            }

            if (printer == null) {
                throw new RuntimeException("Impresora no encontrada: " + printerName);
            }

            DocPrintJob job = printer.createPrintJob();

            Doc doc = new SimpleDoc(
                    zpl.getBytes(StandardCharsets.UTF_8),
                    DocFlavor.BYTE_ARRAY.AUTOSENSE,
                    null
            );

            job.print(doc, null);

            return true;

        } catch (RuntimeException | PrintException e) {
            JOptionPane.showMessageDialog(null, "Error al tratar de imprimir: " + e, "Error", JOptionPane.ERROR_MESSAGE);
        }
        return false;
    }
}
