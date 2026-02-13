package controlador;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.w3c.dom.Document;
import org.w3c.dom.Element;

import java.io.File;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.TransformerException;
import org.w3c.dom.DOMException;

public class CrearPackagingXML {

    public final void crearXml(String rolUnico, String numeroParte, String cantidad) {
        try {
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document doc = builder.newDocument();

            Element packagingList = doc.createElement("PackagingList");
            packagingList.setAttribute("ImportVersion", "3.0.1.1");
            doc.appendChild(packagingList);

            Element packaging = doc.createElement("Packaging");
            packaging.setAttribute("IdPackaging", rolUnico);
            packaging.setAttribute("ComponentName", numeroParte);
            packaging.setAttribute("OriginalQuantity", cantidad);
            packaging.setAttribute("Quantity", cantidad);

            packagingList.appendChild(packaging);

            Transformer transformer = TransformerFactory.newInstance().newTransformer();
            transformer.setOutputProperty(OutputKeys.INDENT, "yes");
            transformer.setOutputProperty(OutputKeys.ENCODING, "utf-8");
            ManejarCarpetas man = new ManejarCarpetas();
            
            transformer.transform(
                    new DOMSource(doc),
                    new StreamResult(new File(man.leerRuta() + "/" + rolUnico + ".xml"))
            );

        } catch (IllegalArgumentException | ParserConfigurationException | TransformerException | DOMException e) {
            JOptionPane.showMessageDialog(null, "Error al generar XML: " + e);
        } catch (IOException ex) {
            Logger.getLogger(CrearPackagingXML.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
}