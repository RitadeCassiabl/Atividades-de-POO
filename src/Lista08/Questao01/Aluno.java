package Lista08.Questao1;

public class Aluno extends Pessoa{

    private float[] notas;

    public Aluno(String nome, String cpf, String dataNascimento, float[] notas) {
        super(nome, cpf, dataNascimento);
        this.notas = notas;
    }

    public float calcularMedia() {
        float soma = 0, media = 0;
        for(int i = 0; i < this.notas.length; i++){
            soma += this.notas[i];
        }
        media = soma / notas.length;
        return media;
    }

    public void mostrarDadosAluno(){
        IO.print("\nInformações do aluno: "+super.getNome());
        IO.print("\nCPF: "+super.getCpf()+"\n");
        IO.print("Data de Nascimento: "+super.getDataNascimento()+"\n");
        for(int i = 0; i < this.notas.length; i++){
            System.out.printf("Nota %d: %.2f\n", i+1,this.notas[i]);
        }
        System.out.printf("Média: %.2f\n\n",this.calcularMedia());
    }
}
