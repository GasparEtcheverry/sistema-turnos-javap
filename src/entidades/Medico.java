package entidades;

public class Medico extends Usuario {


    private String matricula;
    private double valorConsulta;

    public Medico() {
        super();
    }

    public Medico(int id, String nombre, String apellido, String dni, String matricula, double valorConsulta) {
        super(id, nombre, apellido, dni);
        this.matricula = matricula;
        this.valorConsulta = valorConsulta;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public double getValorConsulta() {
        return valorConsulta;
    }

    public void setValorConsulta(double valorConsulta) {
        this.valorConsulta = valorConsulta;
    }

    @Override
    public String toString() {
        return "MÉDICO | " + super.toString() + " | Matrícula: " + matricula + " | Valor Consulta: $" + valorConsulta;
    }
}