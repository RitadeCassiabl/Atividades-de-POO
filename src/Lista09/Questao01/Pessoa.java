package Lista09.Questao01;

import java.util.ArrayList;

public class Pessoa {
    private String nome;
    private String cpf;
    private String dataNascimento;

    public Pessoa(String nome, String cpf, String dataNascimento) {
        this.nome = nome;
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
    }

    public boolean procurarPessoa(String nome, ArrayList<Pessoa> lista){
        boolean procurado = false;
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getNome().equals(nome)) {
                procurado = true;
                break;
            }
        }
        return procurado;
    }

    public float GerenteOUFuncionario(Pessoa pessoa){
        float retorno = 0;
        if(pessoa instanceof Funcionario){
            retorno = ((Funcionario) pessoa).getSalario();
        }
        return retorno;
    }

    public String getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(String dataNascimento) {
        this.dataNascimento = dataNascimento;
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
