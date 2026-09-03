package Lista09.Questao01;

public class Funcionario extends Pessoa {

    private float salario;

    public Funcionario(String nome, String cpf, String dataNascimento, float salario) {
        super(nome, cpf, dataNascimento);
        this.salario = salario;
    }

    public float getSalario() {
        return salario;
    }

    public void setSalario(float salario) {
        this.salario = salario;
    }
}
