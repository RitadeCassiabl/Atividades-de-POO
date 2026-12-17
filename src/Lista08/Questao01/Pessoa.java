package Lista08.Questao01;

import java.util.ArrayList;

public class Pessoa {
    private String nome;
    private String cpf;
    private final String dataNascimento;

    public Pessoa(String nome, String cpf, String dataNascimento) {
        this.nome = nome;
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
    }

    public Pessoa procurarPessoa(String cpf, String nome, ArrayList<Pessoa> lista) {
        Pessoa procurado = null;
        for (Pessoa aux : lista) {
            if (aux.getNome().equals(nome) && aux.getCpf().equals(cpf)) {
                procurado = aux;
            }
        }
        return procurado;
    }

    public void mostrarDados(){}

    public String getDataNascimento() {
        return dataNascimento;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }
}
