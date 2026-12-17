package Lista09.Questao03;

public class TrabalhadorHorista extends Trabalhador {

    private final float salario_hora;
    private final float horas_trabalhadas;

    public TrabalhadorHorista(String matricula, String nome, int idade, Endereco endereco, float salario_hora, float horas_trabalhadas) {
        super(matricula, nome, idade, endereco);
        this.salario_hora = salario_hora;
        this.horas_trabalhadas = horas_trabalhadas;
    }

    public float getSalario() {
        float salario;
        salario = salario_hora * horas_trabalhadas;
        return salario;
    }
}