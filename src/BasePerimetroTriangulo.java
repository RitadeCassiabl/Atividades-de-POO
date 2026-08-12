import java.util.Scanner;

public static void area(float b, float h){
    float result;
    result = (b * h);
    System.out.printf("Valor da área do retângulo: %.2f\n", result);
}

public static void perimetro(float b, float h){
    float result;
    result = b*2 + h*2;
    System.out.printf("Valor do perímetro do retângulo: %.2f\n", result);
}

void main() {

    Scanner sc = new Scanner(System.in);

    int op;
    float base, altura;

    do {
        IO.print("Digite o valor da base do retângulo: ");
        base = sc.nextFloat();

        IO.print("Digite o valor da altura do retângulo: ");
        altura = sc.nextFloat();

        IO.print("\nEscolha a operação: \n");
        IO.print("1 - Calcular o área do retângulo\n");
        IO.print("2 - Calcular a perímetro do retângulo\n");
        IO.print("0 - Sair\n");
        op = sc.nextInt();

        switch (op) {
            case 1 -> area(base, altura);
            case 2 -> perimetro(base, altura);
            default -> IO.print("Saindo ....");
        }

    } while (op > 0);

}
