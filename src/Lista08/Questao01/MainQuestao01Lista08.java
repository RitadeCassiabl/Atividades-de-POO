import Lista08.Questao01.*;

import java.util.*;

final int VETOR_NOTAS_TAMANHO = 4;

void main() {

    Scanner scanner = new Scanner(System.in);
    ArrayList<Pessoa> pessoas = new ArrayList<>();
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
                Pessoa aluno = new Aluno(nome, cpf, dataNascimento, notas);
                pessoas.add(aluno);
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
                Pessoa professor = new Professor(nome, cpf, dataNascimento, salario);
                pessoas.add(professor);
                IO.print("\nProfessor cadastrado com sucesso\n\n");
            }
            case 3 -> {
                IO.print("\n========= Obter média do aluno =========\n");
                String nome;
                Pessoa aux = new Pessoa("aux", "1", "1");
                do {
                    IO.print("Digite o nome do aluno que deseja obter a média: ");
                    nome = scanner.next();
                    if (aux.procurarPessoa(nome, pessoas)) {
                        for (Pessoa aluno : pessoas) {
                            if (aluno.getNome().equals(nome)) {
                                aux.ProfessorOUAluno(aluno, input);
                                break;
                            }
                        }
                    } else {
                        IO.print("Aluno não encontrado! Tente novamente\n");
                    }
                } while (!aux.procurarPessoa(nome, pessoas));
                pessoas.remove(aux);
            }
            case 4 -> {
                IO.print("\n========= Obter informações do aluno =========\n");
                String nome;
                Pessoa aux = new Pessoa("aux", "1", "1");
                do {
                    IO.print("Digite o nome do aluno que deseja obter as informações: ");
                    nome = scanner.next();
                    if (aux.procurarPessoa(nome, pessoas)) {
                        for (Pessoa aluno : pessoas) {
                            if (aluno.getNome().equals(nome)) {
                                aux.ProfessorOUAluno(aluno, input);
                                break;
                            }
                        }
                    } else {
                        IO.print("Aluno não encontrado! Tente novamente\n");
                    }
                } while (!aux.procurarPessoa(nome, pessoas));
                pessoas.remove(aux);
            }
            case 5 -> {
                IO.print("\n========= Obter informações do professor =========\n");
                String nome;
                Pessoa aux = new Pessoa("aux", "1", "1");
                do {
                    IO.print("Digite o nome do professor que deseja obter as informações: ");
                    nome = scanner.next();
                    if (aux.procurarPessoa(nome, pessoas)) {
                        for (Pessoa professor : pessoas) {
                            if (professor.getNome().equals(nome)) {
                                aux.ProfessorOUAluno(professor, input);
                                break;
                            }
                        }
                    } else {
                        IO.print("Professor não encontrado! Tente novamente\n");
                    }
                } while (!aux.procurarPessoa(nome, pessoas));
                pessoas.remove(aux);
            }
            default -> IO.print("Saindo....");
        }
    } while (input > 0 && input < 6);
}
