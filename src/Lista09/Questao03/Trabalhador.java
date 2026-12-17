package Lista09.Questao03;

import java.util.ArrayList;

public class Trabalhador {
    private final String matricula;
    private final String nome;
    private final float salario;
    private final int idade;
    private final Endereco endereco;

    public Trabalhador(String matricula, String nome, float salario, int idade, Endereco endereco) {
        this.endereco = endereco;
        this.idade = idade;
        this.matricula = matricula;
        this.nome = nome;
        this.salario = salario;
    }

    public Trabalhador(String matricula, String nome, int idade, Endereco endereco) {
        this.endereco = endereco;
        this.idade = idade;
        this.matricula = matricula;
        this.nome = nome;
        this.salario = 0;
    }

    public String getNome() {
        return nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public int getIdade() {
        return idade;
    }

    public float getSalario() {
        return salario;
    }

    public void dadosTrabalhador() {
        IO.print("\n========== Dados do Trabalhador ===========\n");
        IO.print("Matricula: " + getMatricula() + "\n");
        IO.print("Nome: " + getNome() + "\n");
        IO.print("Salário: R$" + getSalario() + "\n");
        IO.print("Idade: " + getIdade() + "\n");
        IO.print("\n========== Endereço ===========\n");
        this.endereco.mostrarEndereco();
    }

    public boolean procurarTrabalhador(String matricula, ArrayList<Trabalhador> trabalhadores) {
        boolean encontrado = false;
        for (Trabalhador trabalhador : trabalhadores) {
            if (trabalhador.getMatricula().equals(matricula)) {
                encontrado = true;
                break;
            }
        }
        return encontrado;
    }
}
