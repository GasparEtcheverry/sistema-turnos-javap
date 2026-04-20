package entidades;

public class Paciente extends Usuario {

    public Paciente() {
        super();
    }

    public Paciente(int id, String nombre, String apellido, String dni) {
        super(id, nombre, apellido, dni);
    }

    @Override
    public String toString() {
        return "PACIENTE | " + super.toString();
    }
}