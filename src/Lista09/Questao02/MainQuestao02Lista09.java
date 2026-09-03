import Lista09.Questao02.*;

import java.util.*;

void main() {
    Scanner scanner = new Scanner(System.in);
    Scanner scanner2 = new Scanner(System.in);
    ArrayList<Conta> contas = new ArrayList<>();
    int input = 0;

    do {
        IO.print("======== Sistema de Cadastro do Banco ========\n");
        IO.print("1 - Cadastrar Conta corrente\n");
        IO.print("2 - Cadastrar Poupança\n");
        IO.print("3 - Verificar saldo de uma Conta\n");
        IO.print("4 - Efetuar saque em uma Conta\n");
        IO.print("5 - Efetuar depósito em uma Conta\n");
        IO.print("6 - Executar a rotina de atualização em todas as contas\n");
        IO.print("0 - Sair\n");
        input = scanner2.nextInt();

        switch (input) {
            case 1 -> {
                IO.print("\n========= Cadastro de Conta Corrente =========\n");
                IO.print("Digite o número da conta: \n");
                String numeroDaConta = scanner.next();
                IO.print("Digite o cpf do cliente: \n");
                String cpf = scanner.next();
                IO.print("Digite o nome do banco: \n");
                String banco = scanner.next();
                IO.print("Digite o valor da taxa da conta: \n");
                float taxa = scanner2.nextFloat();


                Conta contaCorrente = new ContaCorrente(cpf, numeroDaConta, taxa, banco);
                contas.add(contaCorrente);

                IO.print("\nConta Corrente criada com sucesso!\n\n");
            }
            case 2 -> {
                IO.print("\n========= Cadastro de Conta Poupança =========\n");
                IO.print("Digite o número da conta: \n");
                String numeroDaConta = scanner2.next();
                IO.print("Digite o cpf do cliente: \n");
                String cpf = scanner.next();
                IO.print("Digite o nome do banco: \n");
                String banco = scanner2.next();
                IO.print("Digite o valor da taxa da conta: \n");
                float taxa = scanner2.nextFloat();


                Conta contaPoupanca = new ContaPoupanca(cpf, numeroDaConta, taxa, banco);
                contas.add(contaPoupanca);

                IO.print("\nConta Poupança criada com sucesso!\n\n");

            }
            case 3 -> {
                IO.print("\n========= Verificar saldo de uma conta =========\n");
                String numeroDaConta;
                Conta aux = new Conta("aux", "1", 1, "aux");
                do {
                    IO.print("Digite o número da conta: \n");
                    numeroDaConta = scanner.next();
                    if (aux.procurarConta(numeroDaConta, contas)) {
                        for (Conta conta : contas) {
                            if (conta.getNumeroDaConta().equals(numeroDaConta)) {
                                System.out.printf("\nSaldo em conta: R$%.2f \n\n", conta.getSaldo());
                                break;
                            }
                        }
                    } else {
                        IO.print("Conta não encontrada! Tente novamente\n");
                    }
                } while (!aux.procurarConta(numeroDaConta, contas));
                contas.remove(aux);
            }
            case 4 -> {
                IO.print("\n========= Realizar saque =========\n");
                String numeroDaConta;
                float valorSaque;
                Conta aux = new Conta("aux", "1", 1, "aux");
                do {
                    IO.print("Digite o número da conta: \n");
                    numeroDaConta = scanner.next();
                    if (aux.procurarConta(numeroDaConta, contas)) {
                        for (Conta conta : contas) {
                            if (conta.getNumeroDaConta().equals(numeroDaConta)) {
                                do {
                                    System.out.printf("Saldo em conta: R$%.2f \n", conta.getSaldo());
                                    IO.print("Digite o valor que deseja sacar: ");
                                    valorSaque = scanner2.nextFloat();
                                    if (conta.sacar(valorSaque)) {
                                        IO.print("Saque realizado com sucesso!\n");
                                        System.out.printf("Novo saldo em conta: R$%.2f \n\n", conta.getSaldo());
                                        break;
                                    } else {
                                        IO.print("Valor muito alto! Tente novamente\n");
                                    }
                                } while (!conta.sacar(valorSaque));
                            }
                        }
                    } else {
                        IO.print("Conta não encontrada! Tente novamente\n");
                    }
                } while (!aux.procurarConta(numeroDaConta, contas));
                contas.remove(aux);

            }
            case 5 -> {
                IO.print("\n========= Realizar depósito =========\n");
                String numeroDaConta;
                Conta aux = new Conta("aux", "1", 1, "aux");
                do {
                    IO.print("Digite o número da conta: \n");
                    numeroDaConta = scanner.next();
                    if (aux.procurarConta(numeroDaConta, contas)) {
                        for (Conta conta : contas) {
                            if (conta.getNumeroDaConta().equals(numeroDaConta)) {
                                System.out.printf("Saldo em conta: R$%.2f \n", conta.getSaldo());
                                IO.print("Digite o valor que deseja depositar: ");
                                float valor = scanner2.nextFloat();
                                conta.depositar(valor);
                                IO.print("Depósito realizado com sucesso!\n");
                                System.out.printf("Novo saldo em conta: R$%.2f \n\n", conta.getSaldo());
                                break;
                            }
                        }
                    } else {
                        IO.print("Conta não encontrada! Tente novamente\n");
                    }
                } while (!aux.procurarConta(numeroDaConta, contas));
                contas.remove(aux);

            }
            case 6 -> {
                IO.print("\n========= Atualização de todas as contas cadastradas =========\n");
                IO.print("Deseja realizar a atualização de todas as contas cadastradas? \n(1 - sim & 0 - não)\n");
                int op = scanner2.nextInt();
                if (op == 1) {
                    for (int i = 0; i < contas.size(); i++) {
                        contas.get(i).atualizarSaldo();
                    }
                    IO.print("\n========= Contas atualizadas =========\n");
                    for (int i = 0; i < contas.size(); i++) {
                        System.out.printf("Conta %s saldo atualizado: R$ %.2f\n", contas.get(i).getNumeroDaConta(), contas.get(i).getSaldo());
                    }
                    IO.print("\n\n");
                }
            }
            default -> IO.print("Saindo....");
        }
    } while (input > 0 && input < 7);
}