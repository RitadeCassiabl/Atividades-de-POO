package Lista15.Questao01;

abstract public class Funcionario {
    private String matricula;
    private String nome;
    private double salarioBase;

    public Funcionario(String matricula, String nome, double salarioBase) {
        this.matricula = matricula;
        this.nome = nome;
        this.salarioBase = salarioBase;
    }

    public void listarDados(){
        IO.print("===================================\n");
        IO.print("Nome: " + getNome() + "\n");
        IO.print("Matrícula: " + getMatricula() + "\n");
        IO.print("Salário: " + getSalarioBase() + "\n");
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getSalarioBase() {
        return salarioBase;
    }

    public void setSalarioBase(double salarioBase) {
        this.salarioBase = salarioBase;
    }

    public abstract void aplicarAumento();

}
