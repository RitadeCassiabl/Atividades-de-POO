package Lista08.Questao01;

public class Professor extends Pessoa{

    private float salario;

    public Professor(String nome, String cpf, String dataNascimento, float salario) {
        super(nome, cpf, dataNascimento);
        this.salario = salario;
    }

    public float getSalario() {
        return salario;
    }

    public void mostrarDadosProfessor(){
        IO.print("\nInformações do professor: "+super.getNome());
        IO.print("\nCPF: "+super.getCpf()+"\n");
        IO.print("Data de Nascimento: "+super.getDataNascimento()+"\n");
        IO.print("Salario: "+getSalario()+"\n\n");
    }
}
