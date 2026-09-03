import Lista01.Aluno;

import java.util.*;

void main() {

    Scanner sc = new Scanner(System.in);

    int op;
    String nome = "";
    float matricula = 0, nota1 = 0, nota2 = 0, media = 0;

    ArrayList<Aluno> alunos = new ArrayList<>();

    do {
        IO.print("\n====== Menu ======");
        IO.print("\n1 - Cadastro de aluno");
        IO.print("\n2 - Calcular média do aluno");
        IO.print("\n3 - Status do estudante");
        IO.print("\n0 - sair\n");
        op = sc.nextInt();

        switch (op) {
            case 1 -> {
                IO.print("\n====== Cadastro de Aluno ======");
                IO.print("\nDigite o nome do aluno: ");
                nome = sc.next();
                IO.print("Digite o número de matrícula do aluno: ");
                matricula = sc.nextFloat();
                IO.print("Digite a nota 1 do aluno: ");
                nota1 = sc.nextFloat();
                IO.print("Digite a nota 2 do aluno: ");
                nota2 = sc.nextFloat();

                Aluno aluno = new Aluno(nome, matricula, nota1, nota2, media);
                alunos.add(aluno);

                IO.print("\nAluno cadastrado com sucesso!\n");
            }
            case 2 -> {
                IO.print("\n====== Calcular média de um aluno ======");
                IO.print("\nDigite o nome do aluno que você deseja calcular a média: ");
                nome = sc.next();
                IO.print("Digite a matrícula do aluno que você deseja calcular a média: ");
                matricula = sc.nextFloat();
                for (Aluno aluno : alunos) {
                    if (aluno.getNome().equals(nome) && aluno.getMatricula() == matricula) {
                        media = (aluno.getNota1() + aluno.getNota2()) / 2;
                        aluno.setMedia(media);
                    }
                    IO.print("\nA média do aluno: " + nome + " é " + media+"\n");
                    break;
                }
            }
            case 3 ->{
                IO.print("\n====== Calcular status de aprovação de um aluno ======");
                IO.print("\nDigite o nome do aluno que voçê deseja consultar o status de aprovação: ");
                nome = sc.next();
                IO.print("Digite a matrícula do aluno que você deseja calcular a média: ");
                matricula = sc.nextFloat();
                for (Aluno aluno : alunos) {
                    if (aluno.getNome().equals(nome) && aluno.getMatricula() == matricula) {
                        if(aluno.getMedia() >= 7 ){
                            IO.print("\nAluno aprovado com média: "+aluno.getMedia()+"\n");
                        } else {
                            IO.print("\nAluno reprovado com média: "+aluno.getMedia()+"\n");
                        }
                    }
                    break;
                }
            }
            default -> IO.print("\nSaindo ...");
        }
    } while (op > 0 && op <= 3);

}
