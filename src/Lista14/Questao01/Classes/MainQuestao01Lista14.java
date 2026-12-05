import Lista14.Questao01.Classes.Autor;
import Lista14.Questao01.Classes.Editora;
import Lista14.Questao01.Classes.Livro;
import Lista14.Questao01.Exceptions.*;

import java.io.IOException;
import java.util.*;

void main() {

    ArrayList<Livro> livros = new ArrayList<>();
    Scanner sc = new Scanner(System.in);
    Scanner sc2 = new Scanner(System.in);
    int opc;

    do {
        IO.print("\n======= Sistema de cadastro de livros ========");
        IO.print("\n1 - Cadastrar Livro");
        IO.print("\n2 - Buscar Livro por ISBN");
        IO.print("\n3 - Buscar Livros por Editora");
        IO.print("\n4 - Buscar Livros por Autor");
        IO.print("\n0 - Sair\n");
        opc = sc.nextInt();

        switch (opc) {
            case 1: {
                IO.print("\n======= Cadastrar Livro =======\n");
                //dados livro
                IO.print("Digite o ISBN do livro: \n");
                String isbn = sc2.nextLine();
                IO.print("Digite o título do livro: \n");
                String titulo = sc2.nextLine();
                IO.print("Digite o ano de edição do livro: \n");
                String anoEdicao = sc2.nextLine();

                //dados autor do livro
                IO.print("Digite o nome do autor do livro: \n");
                String nomeAutor = sc2.nextLine();
                IO.print("Digite a data de nascimento do autor do livro: \n");
                String nascAutor = sc2.nextLine();
                IO.print("Digite a nacionalidade do autor do livro: \n");
                String nacioAutor = sc2.nextLine();

                //dados da editora
                IO.print("Digite o código da editora do livro: \n");
                String codEditora = sc2.nextLine();
                IO.print("Digite o nome da editora do livro: \n");
                String nomeEditora = sc2.nextLine();
                IO.print("Digite o país de origem da editora do livro: \n");
                String paisEditora = sc2.nextLine();
                IO.print("Digite o ano de fundação da editora do livro: \n");
                String anoFundacaoEditora = sc2.nextLine();

                for (Livro l : livros) {
                    if (isbn.equals(l.getISBN())) {
                        try {
                            Autor autor = new Autor(nomeAutor, nascAutor, nacioAutor);
                            Editora editora = new Editora(codEditora, nomeEditora, paisEditora, anoFundacaoEditora);
                            Livro livro = new Livro(autor, editora, isbn, titulo, anoEdicao);
                            livros.add(livro);
                        } catch (ISBNDuplicadoException e) {
                            IO.print("\nO ISBN digitado já foi cadastrado\n");
                        }
                    }
                }
            }
            case 2: {

            }
            case 3: {

            }
            case 4: {

            }
            default: {
                IO.print("Saindo .....");
            }
        }
    } while (opc > 0 && opc < 5);

}

