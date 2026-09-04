package Lista09.Questao03;

public class TrabalhadorIntegral extends Trabalhador {

    public TrabalhadorIntegral(String matricula, String nome, float salario, int idade, Endereco endereco) {
        super(matricula, nome, salario, idade, endereco);
    }

    public float getSalario() {
        float salario;
        if (super.getIdade() <= 30) {
            salario = super.getSalario() + (super.getSalario() * 0.16f);
        } else {
            salario = super.getSalario() + (super.getSalario() * 0.25f);
        }
        return salario;
    }
}