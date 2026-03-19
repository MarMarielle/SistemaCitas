package auth;

import java.io.*;

public class AuthService {

    private final String RUTA = "db/admins.csv";

    public AuthService() {
        validarArchivo();
    }

    private void validarArchivo() {
        try {
            File archivo = new File(RUTA);
            if (!archivo.exists()) {
                archivo.getParentFile().mkdirs();
                archivo.createNewFile();

                FileWriter fw = new FileWriter(archivo);
                fw.write("1,admin,admin123\n");
                fw.close();
            }
        } catch (IOException e) {
            System.out.println("Error creando archivo de admins");
        }
    }

    public boolean login(String usuario, String contrasena) {
        try (BufferedReader br = new BufferedReader(new FileReader(RUTA))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String[] datos = linea.split(",");
                if (datos[1].equals(usuario) && datos[2].equals(contrasena)) {
                    return true;
                }
            }
        } catch (IOException e) {
            System.out.println("Error leyendo admins");
        }
        return false;
    }
}
