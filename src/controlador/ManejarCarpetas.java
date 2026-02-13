package controlador;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Base64;

public class ManejarCarpetas {
    private static final String APP_FOLDER = "config-smt";
    private static final String CONFIG_FILE = "config.dat";

    private File getConfigFile() throws IOException {
        String documentsPath = System.getProperty("user.home") + File.separator + "Documents";
        File configDir = new File(documentsPath, APP_FOLDER);

        if (!configDir.exists()) {
            configDir.mkdirs();
        }

        File configFile = new File(configDir, CONFIG_FILE);

        if (!configFile.exists()) {
            configFile.createNewFile();
        }

        configFile.setReadable(true, true);
        configFile.setWritable(true, true);
        configFile.setExecutable(false);

        return configFile;
    }

    public void guardarRuta(File carpetaSeleccionada) throws IOException {
        File configFile = getConfigFile();
        String ruta = carpetaSeleccionada.getAbsolutePath();
        String encoded = Base64.getEncoder().encodeToString(ruta.getBytes());

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(configFile))) {
            bw.write(encoded);
        }
    }

    public String leerRuta() throws IOException {
        File configFile = getConfigFile();

        try (BufferedReader br = new BufferedReader(new FileReader(configFile))) {
            String encoded = br.readLine();
            if (encoded == null || encoded.isEmpty()) {
                return null;
            }
            return new String(Base64.getDecoder().decode(encoded));
        }
    }
}
