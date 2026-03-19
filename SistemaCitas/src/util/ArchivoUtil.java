package util;

import java.io.File;
import java.io.IOException;

public class ArchivoUtil {

    public static void validarArchivos() {
        crear("db/doctores.csv");
        crear("db/pacientes.csv");
        crear("db/citas.csv");
    }

    private static void crear(String ruta) {
        try {
            File f = new File(ruta);
            if (!f.exists()) {
                f.createNewFile();
            }
        } catch (IOException e) {
            System.out.println("Error creando archivo: " + ruta);
        }
    }
}
