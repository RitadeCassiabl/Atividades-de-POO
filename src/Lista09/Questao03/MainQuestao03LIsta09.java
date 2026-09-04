import Lista09.Questao03.*;

void main() {
    Scanner scanner = new Scanner(System.in);
    Scanner scanner2 = new Scanner(System.in);
    Scanner scanner3 = new Scanner(System.in);
    ArrayList<Trabalhador> trabalhadores = new ArrayList<>();
    int input;

    do {
        IO.print("======== Sistema de Cadastro de Trabalhadores ========\n");
        IO.print("1 - Cadastrar Trabalhador Integral\n");
        IO.print("2 - Cadastrar Trabalhador Horista\n");
        IO.print("3 - Obter salário de um Trabalhador\n");
        IO.print("4 - Obter dados de um Trabalhador\n");
        IO.print("5 - Obter maior salário entre os trabalhadores integrais\n");
        IO.print("6 - Obter maior idade entre os trabalhadores horistas\n");
        IO.print("0 - Sair\n");
        input = scanner2.nextInt();

        switch (input) {
            case 1 -> {
                IO.print("\n========= Cadastro de Trabalhador Integral =========\n");
                IO.print("Digite a matrícula do trabalhador: \n");
                String matricula = scanner.next();
                IO.print("Digite o nome do trabalhador: \n");
                String nome = scanner2.next();
                IO.print("Digite o salário do trabalhador: \n");
                float salario = scanner.nextFloat();
                IO.print("Digite a idade do trabalhador: \n");
                int idade = scanner.nextInt();

                IO.print("\n========= Cadastro do endereço =========\n");
                IO.print("Digite a rua: \n");
                String rua = scanner.next();
                IO.print("Digite o número: \n");
                String numero = scanner.next();
                IO.print("Digite a cidade: \n");
                String cidade = scanner3.next();
                IO.print("Digite o estado: \n");
                String estado = scanner2.next();
                IO.print("Digite o cep: \n");
                String cep = scanner.next();
                IO.print("Digite o complemento: \n");
                String complemento = scanner2.next();
                IO.print("Digite o bairro: \n");
                String bairro = scanner.next();

                Endereco endereco = new Endereco(numero, rua, cidade, estado, cep, complemento, bairro);
                Trabalhador trabalhadorIntegral = new TrabalhadorIntegral(matricula, nome, salario, idade, endereco);
                trabalhadores.add(trabalhadorIntegral);

                IO.print("\nTrabalhador Integral cadastrado com sucesso!\n\n");
            }
            case 2 -> {
                IO.print("\n========= Cadastro de Trabalhador Horista =========\n");
                IO.print("Digite a matrícula do trabalhador: \n");
                String matricula = scanner.next();
                IO.print("Digite o nome do trabalhador: \n");
                String nome = scanner.next();
                IO.print("Digite o salário-hora do trabalhador: \n");
                float salarioHora = scanner.nextFloat();
                IO.print("Digite as horas trabalhadas do trabalhador: \n");
                float horasTrabalhadas = scanner2.nextFloat();
                IO.print("Digite a idade do trabalhador: \n");
                int idade = scanner2.nextInt();

                IO.print("\n========= Cadastro do endereço =========\n");
                IO.print("Digite a rua: \n");
                String rua = scanner.next();
                IO.print("Digite o número: \n");
                String numero = scanner2.next();
                IO.print("Digite a cidade: \n");
                String cidade = scanner3.next();
                IO.print("Digite o estado: \n");
                String estado = scanner.next();
                IO.print("Digite o cep: \n");
                String cep = scanner.next();
                IO.print("Digite o complemento: \n");
                String complemento = scanner2.next();
                IO.print("Digite o bairro: \n");
                String bairro = scanner3.next();

                Endereco endereco = new Endereco(numero, rua, cidade, estado, cep, complemento, bairro);
                Trabalhador trabalhadorHorista = new TrabalhadorHorista(matricula, nome, idade, endereco, salarioHora, horasTrabalhadas);
                trabalhadores.add(trabalhadorHorista);

                IO.print("\nTrabalhador Horista cadastrado com sucesso!\n\n");

            }
            case 3 -> {
                IO.print("\n========= Obter salário de um trabalhador =========\n");
                String matricula;
                Endereco endereco = new Endereco("numero", "rua", "cidade", "estado", "cep", "complemento", "bairro");
                Trabalhador aux = new Trabalhador("aux", "1", 1, endereco);
                do {
                    IO.print("Digite a matrícula do trabalhador: \n");
                    matricula = scanner.next();
                    if (aux.procurarTrabalhador(matricula, trabalhadores)) {
                        for (Trabalhador trabalhador : trabalhadores) {
                            if (trabalhador.getMatricula().equals(matricula)) {
                                System.out.printf("\nSalário do trabalhador: R$%.2f \n\n", trabalhador.getSalario());
                                break;
                            }
                        }
                    } else {
                        IO.print("Trabalhador não encontrado! Tente novamente\n");
                    }
                } while (!aux.procurarTrabalhador(matricula, trabalhadores));
                trabalhadores.remove(aux);
            }
            case 4 -> {
                IO.print("\n========= Obter dados de um trabalhador =========\n");
                String matricula;
                Endereco endereco = new Endereco("numero", "rua", "cidade", "estado", "cep", "complemento", "bairro");
                Trabalhador aux = new Trabalhador("aux", "1", 1, endereco);
                do {
                    IO.print("Digite a matrícula do trabalhador: \n");
                    matricula = scanner.next();
                    if (aux.procurarTrabalhador(matricula, trabalhadores)) {
                        for (Trabalhador trabalhador : trabalhadores) {
                            if (trabalhador.getMatricula().equals(matricula)) {
                                trabalhador.dadosTrabalhador();
                                break;
                            }
                        }
                    } else {
                        IO.print("Trabalhador não encontrado! Tente novamente\n");
                    }
                } while (!aux.procurarTrabalhador(matricula, trabalhadores));
                trabalhadores.remove(aux);
            }
            case 5 -> {
                IO.print("\n========= Obter maior salário entre os trabalhadores integrais =========\n");
                Endereco endereco = new Endereco("numero", "rua", "cidade", "estado", "cep", "complemento", "bairro");
                Trabalhador aux = new Trabalhador("aux", "1", 1, endereco);
                float maiorSalario = trabalhadores.getFirst().getSalario();
                for (Trabalhador trabalhadore : trabalhadores) {
                    if (trabalhadore instanceof TrabalhadorIntegral) {
                        if (trabalhadore.getSalario() > maiorSalario) {
                            maiorSalario = trabalhadore.getSalario();
                            IO.print("Maior salário: R$" + maiorSalario + "\n\n");
                            break;
                        }

                    }
                }
                trabalhadores.remove(aux);
            }
            case 6 -> {
                IO.print("\n========= Obter maior idade entre os trabalhadores horistas =========\n");
                Endereco endereco = new Endereco("numero", "rua", "cidade", "estado", "cep", "complemento", "bairro");
                Trabalhador aux = new Trabalhador("aux", "1", 1, endereco);
                float maiorIdade = trabalhadores.getFirst().getIdade();
                for (Trabalhador trabalhadore : trabalhadores) {
                    if (trabalhadore instanceof TrabalhadorIntegral) {
                        if (trabalhadore.getIdade() > maiorIdade) {
                            maiorIdade = trabalhadore.getIdade();
                            IO.print("Maior idade: " + maiorIdade + "\n\n");
                            break;
                        }

                    }
                }
                trabalhadores.remove(aux);
            }
            default -> IO.print("Saindo....");
        }
    } while (input > 0 && input < 7);
}
