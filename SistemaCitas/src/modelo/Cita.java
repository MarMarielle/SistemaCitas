package modelo;

public class Cita {
    private String idCita;
    private String fecha;
    private String hora;
    private String motivo;
    private String idDoctor;
    private String idPaciente;

    public Cita(String idCita, String fecha, String hora, String motivo,
                String idDoctor, String idPaciente) {
        this.idCita = idCita;
        this.fecha = fecha;
        this.hora = hora;
        this.motivo = motivo;
        this.idDoctor = idDoctor;
        this.idPaciente = idPaciente;
    }

    public String toString() {
        return idCita + "," + fecha + "," + hora + "," + motivo + ","
               + idDoctor + "," + idPaciente;
    }
}


