package modelo;

public class Paciente {
    private String idPaciente;
    private String nombre;

    public Paciente(String idPaciente, String nombre) {
        this.idPaciente = idPaciente;
        this.nombre = nombre;
    }

    public String getIdPaciente() {
        return idPaciente;
    }

    public String getNombre() {
        return nombre;
    }

    public String toString() {
        return idPaciente + "," + nombre;
    }
}
