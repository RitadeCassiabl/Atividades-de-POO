import java.util.*;

import Lista15.Questao02.*;
import Lista15.Questao02.Exceptions.*;

void main() {
    ArrayList<Cliente> clientes = new ArrayList<>();
    Scanner scan = new Scanner(System.in);
    Scanner scan2 = new Scanner(System.in);
    Scanner scan3 = new Scanner(System.in);
    int op;

    do {
        IO.print("\n===== Menu =====\n");
        IO.print("1 - Cadastrar um novo cliente\n");
        IO.print("2 - Registrar um novo pagamento (Cartão de Crédito, PIX ou Boleto)\n");
        IO.print("3 - Listar todos os pagamentos registrados de um cliente\n");
        IO.print("4 - Exibir o cliente com maior volume de compras realizada\n");
        IO.print("0 - Sair\n");
        op = scan.nextInt();

        switch (op) {
            case 1 -> {
                IO.print("\n===== Cadastrar um novo cliente =====");

                boolean cadastroFinalizado = false;

                do {
                    try {
                        IO.print("\nDigite o nome do cliente: \n");
                        String nomeCliente = scan2.nextLine();
                        IO.print("Digite o CPF do cliente no formato (xxx.xxx.xxx-xx): \n");
                        String cpfCliente = scan3.nextLine();

                        if (!Cliente.validarCpf(cpfCliente)) {
                            throw new CpfInvalidoException("\nCPF inválido");
                        }

                        boolean clienteJaCadastrado = false;

                        for (Cliente c : clientes) {
                            if (c.getCpf().equals(cpfCliente)) {
                                clienteJaCadastrado = true;
                                break;
                            }
                        }

                        if (clienteJaCadastrado) {
                            throw new ClienteDuplicadoException("\nCliente já cadastrado!");
                        }

                        ArrayList<Pagamento> pagamentos = new ArrayList<>();
                        Cliente cliente = new Cliente(cpfCliente, nomeCliente, pagamentos);
                        clientes.add(cliente);
                        IO.print("\nCliente cadastrado com sucesso!\n");
                        cadastroFinalizado = true;

                    } catch (CpfInvalidoException | ClienteDuplicadoException e) {
                        IO.print(e.getMessage() + "\n");
                        IO.print("\nDeseja tentar novamente? (S/N)\n");
                        String resposta = scan3.nextLine();
                        if (!resposta.equalsIgnoreCase("S")) {
                            IO.print("\nAção cancelada.\n");
                            break;
                        }
                    } catch (Exception e) {
                        IO.print("\nOcorreu um erro inesperado!\n");
                        break;
                    }
                } while (!cadastroFinalizado);
            }
            case 2 -> {
                IO.print("\n===== Registrar um novo pagamento =====");

                boolean clienteEncontrado = false;

                do {
                    try {
                        IO.print("\nDigite o CPF do cliente para registrar o pagamento: ");
                        String cpfCliente = scan3.nextLine();

                        if (!Cliente.validarCpf(cpfCliente)) {
                            throw new CpfInvalidoException("\nCPF inválido");
                        }

                        for (Cliente cliente : clientes) {
                            if(cliente.getCpf().equals(cpfCliente)) {
                                clienteEncontrado = true;
                                Pagamento pagamento;

                                IO.print("\nDigite o código da transação: \n");
                                String codigoTransacao = scan3.nextLine();
                                IO.print("Digite a data do pagamento: \n");
                                String dataPagamento = scan3.nextLine();
                                IO.print("Digite o valor da compra: \n");
                                double valorCompra = scan.nextDouble();
                                IO.print("\nQual é o tipo de pagamento:\n1 - Pix\n2 - Boleto\n3 - Cartão\n");
                                int tipoPagamento = scan2.nextInt();

                                if (tipoPagamento == 1) {
                                    pagamento = new PagamentoPix(codigoTransacao, valorCompra, dataPagamento);
                                } else if (tipoPagamento == 2) {
                                    IO.print("\nDigite os dias para o vencimento do boleto: \n");
                                    int diasVencimento = scan.nextInt();
                                    pagamento = new PagamentoBoleto(codigoTransacao, valorCompra, dataPagamento, diasVencimento);
                                } else if (tipoPagamento == 3) {
                                    IO.print("\nDigite o número de parcelas: \n");
                                    int parcelas = scan.nextInt();
                                    pagamento = new PagamentoCartao(codigoTransacao, valorCompra, dataPagamento, parcelas);
                                } else {
                                    throw new ValorInvalidoException("Tipo de pagamento inválido!\n");
                                }

                                cliente.addPagamento(pagamento);
                                IO.print("\nPagamento registrado com sucesso!\n");
                                break;
                            }
                        }
                        if (!clienteEncontrado) {
                            throw new ClienteNaoEncontradoException("\nO cliente solicitado não foi encontrado!");
                        }

                    } catch (CpfInvalidoException | ClienteNaoEncontradoException e) {
                        IO.print(e.getMessage() + "\n");
                        IO.print("\nDeseja tentar novamente? (S/N)\n");
                        String resposta = scan3.nextLine();
                        if (!resposta.equalsIgnoreCase("S")) {
                            IO.print("\nAção cancelada.\n");
                            break;
                        }
                    } catch (Exception e) {
                        IO.print("\nOcorreu um erro inesperado!\n");
                        break;
                    }
                } while (!clienteEncontrado);
            }
            case 3 -> {
                IO.print("\n===== Listar pagamentos de um cliente =====\n");

                boolean clienteEncontrado = false;

                do {
                    try {
                        IO.print("Digite o CPF do cliente para registrar o pagamento: ");
                        String cpfCliente = scan3.nextLine();

                        if (!Cliente.validarCpf(cpfCliente)) {
                            throw new CpfInvalidoException("\nCPF inválido");
                        }

                        for (Cliente cliente : clientes) {
                            if (cliente.getCpf().equals(cpfCliente)) {
                                clienteEncontrado = true;
                                System.out.printf("Pagamentos do cliente: %s: \n", cliente.getNome());
                                cliente.listarPagamentos();
                            }
                        }

                        if (!clienteEncontrado) {
                            throw new ClienteNaoEncontradoException("\nO cliente solicitado não foi encontrado!");
                        }

                    } catch (CpfInvalidoException | ClienteNaoEncontradoException e) {
                        IO.print(e.getMessage() + "\n");
                        IO.print("\nDeseja tentar novamente? (S/N)\n");
                        String resposta = scan3.nextLine();
                        if (!resposta.equalsIgnoreCase("S")) {
                            IO.print("\nAção cancelada.\n");
                            break;
                        }
                    } catch (Exception e) {
                        IO.print("\nOcorreu um erro inesperado!\n");
                        break;
                    }
                } while (!clienteEncontrado);
            }
            case 4 -> {
                IO.print("\n===== Cliente com o maior volume de compras realizado =====\n");

                if (clientes.isEmpty()) {
                    IO.print("\nNenhum cliente foi encontrado!\n");
                } else {
                    String nomeClienteMaiorValor = null;
                    double maiorValorCompra = -1;

                    for (Cliente c : clientes) {
                        double somatorioPagamentos = 0;

                        for (Pagamento p : c.getPagamentos()) {
                            somatorioPagamentos += p.calcularValorFinal();
                        }

                        if (somatorioPagamentos > maiorValorCompra) {
                            nomeClienteMaiorValor = c.getNome();
                            maiorValorCompra = somatorioPagamentos;
                        }
                    }

                    IO.print("Nome: " + nomeClienteMaiorValor + "\n Valor final das compras: " + maiorValorCompra + "\n");
                }
            }
            default -> IO.print("Saindo . . .");
        }

    } while (op > 0 && op < 5);
}
