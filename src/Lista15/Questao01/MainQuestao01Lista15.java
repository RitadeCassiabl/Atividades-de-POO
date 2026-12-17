import Lista15.Questao01.*;
import Lista15.Questao01.Exceptions.DepartamentoNaoEncontradoException;
import Lista15.Questao01.Exceptions.FuncionarioJaExisteException;
import Lista15.Questao01.Exceptions.ValorInvalidoException;

import java.util.*;

void main() {
    Scanner scan = new Scanner(System.in);
    Scanner scan2 = new Scanner(System.in);
    Scanner scan3 = new Scanner(System.in);
    ArrayList<Departamento> departamentos = new ArrayList<>();
    int op;

    do {
        IO.print("\n===== Menu =====\n");
        IO.print("1 - Cadastrar novo Departamento\n");
        IO.print("2 - Cadastrar novo Funcionario\n");
        IO.print("3 - Aplicar aumento aos funcionários de um Departamento\n");
        IO.print("4 - Listar funcionários de um Departamento\n");
        IO.print("5 - Listar todos os departamentos, o número de funcionários e o valor total da folha de pagamento\n");
        IO.print("6 - Exibir a folha de pagamento\n");
        IO.print("0 - Sair\n");
        op = scan.nextInt();

        switch (op) {
            case 1 -> {
                IO.print("\n===== Cadastrar novo Departamento =====\n");
                IO.print("Digite o nome do departamento: \n");
                String nomeDepartamento = scan2.nextLine();
                IO.print("Digite o código do departamento: \n");
                String codDepartamento = scan2.nextLine();
                IO.print("Digite a sigla do departamento\n");
                String siglaDepartamento = scan2.nextLine();

                ArrayList<Funcionario> funcionarios = new ArrayList<>();
                Departamento departamento = new Departamento(codDepartamento, nomeDepartamento, siglaDepartamento, funcionarios);
                departamentos.add(departamento);
                IO.print("\nDepartamento cadastrado com sucesso!\n");
            }
            case 2 -> {
                IO.print("\n===== Cadastrar novo Funcionario =====\n");

                boolean depEncontrado = false;

                do {
                    try {
                        IO.print("Digite a sigla do departamento para cadastrar o funcionário: \n");
                        String siglaDepartamento = scan3.nextLine();

                        for (Departamento departamento : departamentos) {
                            if (departamento.getSigla().equals(siglaDepartamento)) {
                                depEncontrado = true;
                                IO.print("\nDigite o nome do funcionário: \n");
                                String nomeFuncionario = scan3.nextLine();
                                IO.print("Digite a matrícula do funcionário: \n");
                                String matriculaFuncionario = scan3.nextLine();
                                IO.print("Digite o salário base\n");
                                double salarioBase = scan2.nextDouble();
                                IO.print("\nQual é o cargo do funcionário:\n1 - Gerente\n2 - Assistente Administrativo\n3 - Estagiário\n");
                                int cargoFuncionario = scan2.nextInt();

                                Funcionario funcionario;

                                if (cargoFuncionario == 1) {
                                    funcionario = new Gerente(matriculaFuncionario, nomeFuncionario, salarioBase);
                                } else if (cargoFuncionario == 2) {
                                    funcionario = new AssistenteAdministrativo(matriculaFuncionario, nomeFuncionario, salarioBase);
                                } else if (cargoFuncionario == 3) {
                                    funcionario = new Estagiario(matriculaFuncionario, nomeFuncionario, salarioBase);
                                } else {
                                    IO.print("Cargo inválido!\n");
                                    return;
                                }

                                departamento.addFuncionario(funcionario);
                                IO.print("\nFuncionário cadastrado com sucesso!\n");
                                break;
                            }
                        }
                        if (!depEncontrado) {
                            throw new DepartamentoNaoEncontradoException("\nO departamento solicitado não foi encontrado!");
                        }

                    } catch (DepartamentoNaoEncontradoException e) {
                        IO.print(e.getMessage() + "\n");
                        IO.print("\nDeseja tentar novamente? (S/N)\n");
                        String resposta = scan3.nextLine();
                        if (!resposta.equalsIgnoreCase("S")) {
                            IO.print("\nAção cancelada.\n");
                            break;
                        }
                    } catch (FuncionarioJaExisteException e) {
                        IO.print(e.getMessage() + "\n");
                    }
                    catch (Exception e) {
                        IO.print("\nOcorreu um erro inesperado!\n");
                    }
                } while (!depEncontrado);
            }
            case 3 -> {
                IO.print("\n===== Aplicar Aumentos =====\n");

                boolean depEncontrado = false;

                do {
                    try {
                        IO.print("Digite a sigla do departamento para aplicar os aumentos: \n");
                        String siglaDepartamento = scan3.nextLine();

                        for (Departamento departamento : departamentos) {
                            if (departamento.getSigla().equals(siglaDepartamento)) {
                                depEncontrado = true;
                                departamento.aplicarAumento();
                                IO.print("\nAumentos aplicados!\n");
                                break;
                            }
                        }
                        if (!depEncontrado) {
                            throw new DepartamentoNaoEncontradoException("\nO departamento solicitado não foi encontrado!");
                        }
                    } catch (ValorInvalidoException | DepartamentoNaoEncontradoException e) {
                        IO.print(e.getMessage() + "\n");
                        IO.print("\nDeseja tentar novamente? (S/N)\n");
                        String resposta = scan3.nextLine();
                        if (!resposta.equalsIgnoreCase("S")) {
                            IO.print("\nAção cancelada.\n");
                            break;
                        }
                    } catch (Exception e) {
                        IO.print("\nOcorreu um erro inesperado!\n");
                    }
                } while (!depEncontrado);
            }
            case 4 -> {
                IO.print("\n===== Listar Funcionários =====\n");

                boolean depEncontrado = false;

                do {
                    try {
                        IO.print("Digite a sigla do departamento para listar os funcionários: \n");
                        String siglaDepartamento = scan3.nextLine();

                        for (Departamento departamento : departamentos) {
                            if (departamento.getSigla().equals(siglaDepartamento)) {
                                depEncontrado = true;
                                IO.print("\nFuncionários do departamento: " + siglaDepartamento + "\n");
                                for (int i = 0; i < departamento.getFuncionarios().size(); i++) {
                                    departamento.getFuncionarios().get(i).listarDados();
                                }
                                break;
                            }
                        }
                        if (!depEncontrado) {
                            throw new DepartamentoNaoEncontradoException("\nO departamento solicitado não foi encontrado!");
                        }
                    } catch (DepartamentoNaoEncontradoException e) {
                        IO.print(e.getMessage() + "\n");
                        IO.print("\nDeseja tentar novamente? (S/N)\n");
                        String resposta = scan3.nextLine();
                        if (!resposta.equalsIgnoreCase("S")) {
                            IO.print("\nAção cancelada.\n");
                            break;
                        }
                    } catch (Exception e) {
                        IO.print("\nOcorreu um erro inesperado!\n");
                    }
                } while (!depEncontrado);
            }
            case 5 -> {
                IO.print("\n===== Listar Departamentos =====\n");
                for (Departamento departamento : departamentos) {
                    IO.print("Nome do departamento: " + departamento.getNome());
                    IO.print("\nTotal da folha de pagamento: " + departamento.folhaPagamento());
                    IO.print("\nNúmero de funcionários: " + departamento.getFuncionarios().size());
                    IO.print("\n===================================\n");
                }
            }
            case 6 -> {
                IO.print("\n===== Folha de pagamento =====\n");

                boolean depEncontrado = false;

                do {
                    try {
                        IO.print("Digite a sigla do departamento para exibir a folha de pagamento: \n");
                        String siglaDepartamento = scan3.nextLine();

                        for (Departamento departamento : departamentos) {
                            if (departamento.getSigla().equals(siglaDepartamento)) {
                                depEncontrado = true;
                                for (int i = 0; i < departamento.getFuncionarios().size(); i++) {
                                    departamento.getFuncionarios().get(i).listarDados();
                                }
                                IO.print("===================================");
                                IO.print("\nTotal da folha de pagamento: " + departamento.folhaPagamento() + "\n");
                                IO.print("===================================\n");
                            }
                        }
                        if (!depEncontrado) {
                            throw new DepartamentoNaoEncontradoException("\nO departamento solicitado não foi encontrado!");
                        }
                    } catch (DepartamentoNaoEncontradoException e) {
                        IO.print(e.getMessage() + "\n");
                        IO.print("\nDeseja tentar novamente? (S/N)\n");
                        String resposta = scan3.nextLine();
                        if (!resposta.equalsIgnoreCase("S")) {
                            IO.print("\nAção cancelada.\n");
                            break;
                        }
                    } catch (Exception e) {
                        IO.print("\nOcorreu um erro inesperado!\n");
                    }
                } while (!depEncontrado);
            }
            default -> IO.print("\nSaindo . . .");
        }

    } while (op > 0 && op < 7);
}
