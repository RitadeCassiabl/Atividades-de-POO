import Lista08.Questao1.*;

import java.util.*;

final int VETOR_NOTAS_TAMANHO = 4;

void main() {

    Scanner scanner = new Scanner(System.in);
    ArrayList<Professor> professores = new ArrayList<>();
    ArrayList<Aluno> alunos = new ArrayList<>();
    int input = 0;
    float[] notas = new float[VETOR_NOTAS_TAMANHO];

    do {
        IO.print("======== Sistema de cadastro de alunos e professores ========\n");
        IO.print("1 - Cadastro de alunos\n");
        IO.print("2 - Cadastro de professores\n");
        IO.print("3 - Obter média de um aluno\n");
        IO.print("4 - Obter informações de um aluno\n");
        IO.print("5 - Obter informações de um professor\n");
        IO.print("0 - Sair\n");
        input = scanner.nextInt();

        switch (input) {
            case 1 -> {
                IO.print("\n========= Cadastro de alunos =========\n");
                IO.print("Digite o nome do aluno: ");
                String nome = scanner.next();
                IO.print("Digite o cpf do aluno: ");
                String cpf = scanner.next();
                IO.print("Digite a data de nascimento do aluno: ");
                String dataNascimento = scanner.next();
                for (int i = 0; i < notas.length; i++) {
                    System.out.printf("Digite a nota %d  aluno: ", i + 1);
                    notas[i] = scanner.nextFloat();
                }
                Aluno aluno = new Aluno(nome, cpf, dataNascimento, notas);
                alunos.add(aluno);
                IO.print("\nAluno cadastrado com sucesso\n\n");
            }
            case 2 -> {
                IO.print("\n========= Cadastro de professores =========\n");
                IO.print("Digite o nome do professor: ");
                String nome = scanner.next();
                IO.print("Digite o cpf do professor: ");
                String cpf = scanner.next();
                IO.print("Digite a data de nascimento do professor: ");
                String dataNascimento = scanner.next();
                IO.print("Digite o valor do salário do professor: ");
                float salario = scanner.nextFloat();
                Professor professor = new Professor(nome, cpf, dataNascimento, salario);
                professores.add(professor);
                IO.print("\nProfessor cadastrado com sucesso\n\n");
            }
            case 3 -> {
                IO.print("\n========= Obter média do aluno =========\n");
                IO.print("Digite o nome do aluno que deseja obter a média: ");
                String nome = scanner.next();
                for (Aluno aluno : alunos) {
                    if (aluno.getNome().equals(nome)) {
                        IO.print("\nA média do aluno: " + nome + " é " + aluno.calcularMedia() + "\n\n");
                    }
                }
            }
            case 4 -> {
                IO.print("\n========= Obter informações do aluno =========\n");
                IO.print("Digite o nome do aluno que deseja obter as informações: ");
                String nome = scanner.next();
                for (Aluno aluno : alunos) {
                    if (aluno.getNome().equals(nome)) {
                        aluno.mostrarDadosAluno();
                    }
                }
            }
            case 5 -> {
                IO.print("\n========= Obter informações do professor =========\n");
                IO.print("Digite o nome do professor que deseja obter a as informações: ");
                String nome = scanner.next();
                for (Professor professor : professores) {
                    if (professor.getNome().equals(nome)) {
                        professor.mostrarDadosProfessor();
                    }
                }
            }
            default -> IO.print("Saindo....");
        }
    } while (input > 0 && input < 6);
}
