import Lista09.Questao01.*;

import java.util.*;

void main() {
    Scanner scanner = new Scanner(System.in);
    ArrayList<Pessoa> pessoas = new ArrayList<>();


    int input = 0;

    do {
        IO.print("======== Sistema de cadastro de funcionários e gerentes ========\n");
        IO.print("1 - Cadastro de funcionário\n");
        IO.print("2 - Cadastro de gerente\n");
        IO.print("3 - Obter salário de um funcionário\n");
        IO.print("4 - Obter salário de um gerente\n");
        IO.print("0 - Sair\n");
        input = scanner.nextInt();

        switch (input) {
            case 1 -> {
                IO.print("\n========= Cadastro de funcionários =========\n");
                IO.print("Digite o nome do funcionário: \n");
                String nome = scanner.next();
                IO.print("Digite o cpf do funcionário: \n");
                String cpf = scanner.next();
                IO.print("Digite a data de nascimento do funcionário: \n");
                String dataNascimento = scanner.next();
                IO.print("Digite o salário do funcionário: \n");
                float salario = scanner.nextFloat();

                Pessoa funcionario = new Funcionario(nome, cpf, dataNascimento, salario);
                pessoas.add(funcionario);

                IO.print("\nFuncionário cadastrado com sucesso!\n\n");
            }
            case 2 -> {
                IO.print("\n========= Cadastro de gerentes =========\n");
                IO.print("Digite o nome do gerente: \n");
                String nome = scanner.next();
                IO.print("Digite o cpf do gerente: \n");
                String cpf = scanner.next();
                IO.print("Digite a data de nascimento do gerente: \n");
                String dataNascimento = scanner.next();
                IO.print("Digite o salário do gerente: \n");
                float salario = scanner.nextFloat();
                IO.print("Digite o departamento do gerente: \n");
                String departamento = scanner.next();

                Pessoa gerente = new Gerente(nome, cpf, dataNascimento, salario, departamento);
                pessoas.add(gerente);

                IO.print("\nGerente cadastrado com sucesso!\n\n");

            }
            case 3 -> {
                IO.print("\n========= Obter salário do funcionário =========\n");
                String nome;
                Pessoa aux = new Pessoa("aux", "1", "1");
                do {
                    IO.print("Digite o nome do funcionário: \n");
                    nome = scanner.next();
                    if (aux.procurarPessoa(nome, pessoas)) {
                        for (Pessoa funcionario : pessoas) {
                            if (funcionario.getNome().equals(nome)) {
                                IO.print("Salário do funcionário "+nome+": "+aux.GerenteOUFuncionario(funcionario) + "\n\n");
                                break;
                            }
                        }
                    } else {
                        IO.print("Funcionário não encontrado! Tente novamente\n");
                    }
                } while (!aux.procurarPessoa(nome, pessoas));
                pessoas.remove(aux);
            }
            case 4 -> {
                IO.print("\n========= Obter salário do gerente =========\n");
                String nome;
                Pessoa aux = new Pessoa("aux", "1", "1");
                do {
                    IO.print("Digite o nome do gerente: \n");
                    nome = scanner.next();
                    if (aux.procurarPessoa(nome, pessoas)) {
                        for (Pessoa gerente : pessoas) {
                            if (gerente.getNome().equals(nome)) {
                                IO.print("Salário do gerente "+nome+": "+aux.GerenteOUFuncionario(gerente) + "\n\n");
                                break;
                            }
                        }
                    } else {
                        IO.print("Gerente não encontrado!\n");
                    }
                } while (!aux.procurarPessoa(nome, pessoas));
                pessoas.remove(aux);

            }
            default -> IO.print("Saindo....");
        }
    } while (input > 0 && input < 6);

}
