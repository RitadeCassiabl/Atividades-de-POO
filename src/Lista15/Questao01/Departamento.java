package Lista15.Questao01;
import Lista15.Questao01.Exceptions.*;
import java.util.ArrayList;

public class Departamento {
    public String codigo;
    public String nome;
    public String sigla;
    public ArrayList<Funcionario> funcionarios;

    public Departamento(String codigo, String nome, String sigla, ArrayList<Funcionario> funcionarios) {
        this.codigo = codigo;
        this.nome = nome;
        this.sigla = sigla;
        this.funcionarios = funcionarios;
    }

    public Departamento() {
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public void addFuncionario(Funcionario funcionario) {
        for (Funcionario f : funcionarios) {
            if (funcionario.getMatricula().equals(f.getMatricula())) {
                throw new FuncionarioJaExisteException("O funcionario já foi cadastrado!");
            }
        }

        this.funcionarios.add(funcionario);
    }

    public void aplicarAumento(){
        for(Funcionario funcionario : funcionarios){
            funcionario.aplicarAumento();
        }
    }

    public double folhaPagamento() {
        double valorTotalFolha = 0;
        for (Funcionario f : funcionarios) {
            valorTotalFolha += f.getSalarioBase();
        }

        return valorTotalFolha;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSigla() {
        return sigla;
    }

    public void setSigla(String sigla) {
        this.sigla = sigla;
    }

    public ArrayList<Funcionario> getFuncionarios() {
        return funcionarios;
    }

    public void setFuncionarios(ArrayList<Funcionario> funcionarios) {
        this.funcionarios = funcionarios;
    }
}
