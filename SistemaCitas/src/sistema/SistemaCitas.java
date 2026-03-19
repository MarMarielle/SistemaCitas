package sistema;

import auth.AuthService;
import modelo.*;
import util.ArchivoUtil;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class SistemaCitas {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        AuthService auth = new AuthService();

        System.out.println("=== SISTEMA DE CITAS MÉDICAS ===");
        System.out.print("Usuario: ");
        String usuario = sc.nextLine();
        System.out.print("Contraseña: ");
        String pass = sc.nextLine();

        if (!auth.login(usuario, pass)) {
            System.out.println("Acceso denegado ❌");
            return;
        }

        ArchivoUtil.validarArchivos();
        menu();
    }

    private static void menu() {
        int op;
        do {
            System.out.println("\n1. Alta doctor");
            System.out.println("2. Alta paciente");
            System.out.println("3. Crear cita");
            System.out.println("4. Salir");
            op = sc.nextInt();
            sc.nextLine();

            switch (op) {
                case 1 -> altaDoctor();
                case 2 -> altaPaciente();
                case 3 -> altaCita();
            }
        } while (op != 4);
    }

    private static void altaDoctor() {
        try {
            System.out.print("ID: ");
            String id = sc.nextLine();
            System.out.print("Nombre: ");
            String nombre = sc.nextLine();
            System.out.print("Especialidad: ");
            String esp = sc.nextLine();

            Doctor d = new Doctor(id, nombre, esp);
            guardar("db/doctores.csv", d.toString());
            System.out.println("Doctor registrado ✔");
        } catch (Exception e) {
            System.out.println("Error al registrar doctor");
        }
    }

    private static void altaPaciente() {
        try {
            System.out.print("ID: ");
            String id = sc.nextLine();
            System.out.print("Nombre: ");
            String nombre = sc.nextLine();

            Paciente p = new Paciente(id, nombre);
            guardar("db/pacientes.csv", p.toString());
            System.out.println("Paciente registrado ✔");
        } catch (Exception e) {
            System.out.println("Error al registrar paciente");
        }
    }

    private static void altaCita() {
        try {
            System.out.print("ID: ");
            String id = sc.nextLine();
            System.out.print("Fecha: ");
            String fecha = sc.nextLine();
            System.out.print("Hora: ");
            String hora = sc.nextLine();
            System.out.print("Motivo: ");
            String motivo = sc.nextLine();
            System.out.print("ID Doctor: ");
            String idD = sc.nextLine();
            System.out.print("ID Paciente: ");
            String idP = sc.nextLine();

            Cita c = new Cita(id, fecha, hora, motivo, idD, idP);
            guardar("db/citas.csv", c.toString());
            System.out.println("Cita registrada ✔");
        } catch (Exception e) {
            System.out.println("Error al registrar cita");
        }
    }

    private static void guardar(String ruta, String texto) {
        try (FileWriter fw = new FileWriter(ruta, true)) {
            fw.write(texto + "\n");
        } catch (IOException e) {
            System.out.println("Error al guardar archivo");
        }
    }
}
