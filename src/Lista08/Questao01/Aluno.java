package Lista08.Questao01;

public class Aluno extends Pessoa {

    private final float[] notas;

    public Aluno(String nome, String cpf, String dataNascimento, float[] notas) {
        super(nome, cpf, dataNascimento);
        this.notas = notas;
    }

    public void calcularMedia() {
        float soma = 0, media = 0;
        for (int i = 0; i < this.notas.length; i++) {
            soma += this.notas[i];
        }
        media = soma / notas.length;
        IO.print("Média do aluno " + super.getNome() + ": " + media + "\n");
    }

    public void mostrarDados() {
        IO.print("\nInformações do aluno: " + super.getNome());
        IO.print("\nCPF: " + super.getCpf() + "\n");
        IO.print("Data de Nascimento: " + super.getDataNascimento() + "\n");
        for (int i = 0; i < this.notas.length; i++) {
            System.out.printf("Nota %d: %.2f\n", i + 1, this.notas[i]);
        }
        this.calcularMedia();
    }
}
