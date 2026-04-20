package entidades;

public class Turno {

    private int id;
    private int idPaciente;
    private int idMedico;
    private String fecha;
    private String hora;

    public Turno() {
    }

    public Turno(int id, int idPaciente, int idMedico, String fecha, String hora) {
        this.id = id;
        this.idPaciente = idPaciente;
        this.idMedico = idMedico;
        this.fecha = fecha;
        this.hora = hora;
    }

    public int getId() { //metodo
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getIdPaciente() {
        return idPaciente;
    }

    public void setIdPaciente(int idPaciente) {
        this.idPaciente = idPaciente;
    }

    public int getIdMedico() {
        return idMedico;
    }

    public void setIdMedico(int idMedico) {
        this.idMedico = idMedico;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getHora() {
        return hora;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }

    @Override
    public String toString() {
        return "Turno: " + "Id: " + id + " ID Paciente: " + idPaciente +
                " ID Medico: " + idMedico + " Fecha: " + fecha + " Hora: " + hora;
    }
}