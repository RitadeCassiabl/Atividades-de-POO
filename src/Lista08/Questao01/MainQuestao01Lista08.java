import Lista08.Questao01.*;

import java.util.*;

final int VETOR_NOTAS_TAMANHO = 4;

void main() {

    Scanner scanner = new Scanner(System.in);
    Scanner scanner2 = new Scanner(System.in);
    Scanner scanner3 = new Scanner(System.in);
    ArrayList<Pessoa> pessoas = new ArrayList<>();
    int input = 0;

    do {
        IO.print("======== Sistema de cadastro de alunos e professores ========\n");
        IO.print("1 - Cadastro de alunos\n");
        IO.print("2 - Cadastro de professores\n");
        IO.print("3 - Obter média de um aluno\n");
        IO.print("4 - Obter informações de um aluno\n");
        IO.print("5 - Obter informações de um professor\n");
        IO.print("0 - Sair\n");
        input = scanner3.nextInt();

        switch (input) {
            case 1 -> {
                IO.print("\n========= Cadastro de alunos =========\n");
                IO.print("Digite o nome do aluno: ");
                String nome = scanner.next();
                IO.print("Digite o cpf do aluno: ");
                String cpf = scanner2.next();
                IO.print("Digite a data de nascimento do aluno: ");
                String dataNascimento = scanner2.next();
                float[] notas = new float[VETOR_NOTAS_TAMANHO];
                for (int i = 0; i < notas.length; i++) {
                    System.out.printf("Digite a nota %d  aluno: ", i + 1);
                    notas[i] = scanner2.nextFloat();
                }
                Pessoa aluno = new Aluno(nome, cpf, dataNascimento, notas);
                pessoas.add(aluno);
                IO.print("\nAluno cadastrado com sucesso\n\n");
            }
            case 2 -> {
                IO.print("\n========= Cadastro de professores =========\n");
                IO.print("Digite o nome do professor: ");
                String nome = scanner.next();
                IO.print("Digite o cpf do professor: ");
                String cpf = scanner2.next();
                IO.print("Digite a data de nascimento do professor: ");
                String dataNascimento = scanner.next();
                IO.print("Digite o valor do salário do professor: ");
                float salario = scanner2.nextFloat();
                Pessoa professor = new Professor(nome, cpf, dataNascimento, salario);
                pessoas.add(professor);
                IO.print("\nProfessor cadastrado com sucesso\n\n");
            }
            case 3 -> {
                IO.print("\n========= Obter média do aluno =========\n");
                Pessoa aux = new Pessoa("aux", "1", "1");
                Pessoa aluno;
                boolean encontrado = false;
                do {
                    IO.print("Digite o nome do aluno que deseja obter a média: ");
                    String nome = scanner.next();
                    IO.print("Digite o cpf do aluno que deseja obter a média: ");
                    String cpf = scanner.next();
                    aluno = aux.procurarPessoa(cpf, nome, pessoas);
                    if (aluno instanceof Aluno alunoaux) {
                        alunoaux.calcularMedia();
                        encontrado = true;
                    } else {
                        IO.print("Aluno não encontrado! Tente novamente\n");
                    }
                } while (!encontrado);
            }
            case 4 -> {
                IO.print("\n========= Obter informações do aluno =========\n");
                Pessoa aux = new Pessoa("aux", "1", "1");
                Pessoa aluno;
                boolean encontrado = false;
                do {
                    IO.print("Digite o nome do aluno que deseja obter as informações: ");
                    String nome = scanner.next();
                    IO.print("Digite o cpf do aluno que deseja obter a média: ");
                    String cpf = scanner.next();
                    aluno = aux.procurarPessoa(cpf, nome, pessoas);
                    if (aluno != null) {
                        aluno.mostrarDados();
                        encontrado = true;
                    } else {
                        IO.print("Aluno não encontrado! Tente novamente\n");
                    }
                } while (!encontrado);
            }
            case 5 -> {
                IO.print("\n========= Obter informações do professor =========\n");
                Pessoa aux = new Pessoa("aux", "1", "1");
                Pessoa professor;
                boolean encontrado = false;
                do {
                    IO.print("Digite o nome do professor que deseja obter as informações: ");
                    String nome = scanner.next();
                    IO.print("Digite o cpf do professor que deseja obter as informações: ");
                    String cpf = scanner.next();
                    professor = aux.procurarPessoa(cpf, nome, pessoas);
                    if (professor != null) {
                        professor.mostrarDados();
                        encontrado = true;
                    } else {
                        IO.print("Professor não encontrado! Tente novamente\n");
                    }
                } while (!encontrado);
            }
            default -> IO.print("Saindo....");
        }
    } while (input > 0 && input < 6);
}
