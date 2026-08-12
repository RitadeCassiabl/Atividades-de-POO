import java.util.Scanner;

public static float Soma(float a, float b) {
    float result;

    result = a + b;

    return result;
}

public static float Subtracao(float a, float b) {
    float result;

    result = a - b;

    return result;
}

public static float Multiplicacao(float a, float b) {
    float result;

    result = a * b;

    return result;
}

public static void Divisao(float a, float b) {
    float result;

    if (b != 0) {
        result = a / b;
        IO.print("Resultado: " + result+"\n");
    } else {
        IO.print("Divisões por 0 não podem ser feitas\n");
    }
}

void main() {

    Scanner sc = new Scanner(System.in);

    int op;
    float valor1, valor2;

    do {
        IO.print("Digite o primeiro valor: ");
        valor1 = sc.nextFloat();

        IO.print("Digite o segundo valor: ");
        valor2 = sc.nextFloat();

        IO.print("\nEscolha a operação: \n");
        IO.print("1 - Soma\n");
        IO.print("2 - Subtração\n");
        IO.print("3 - Multiplicação\n");
        IO.print("4 - Divisão\n");
        IO.print("0 - Sair\n");
        op = sc.nextInt();

        switch (op) {
            case 1 -> IO.print("Resultado: " + Soma(valor1, valor2)+"\n");
            case 2 -> IO.print("\nResultado: " + Subtracao(valor1, valor2)+"\n");
            case 3 -> IO.print("\nResultado: " + Multiplicacao(valor1, valor2)+"\n");
            case 4 -> Divisao(valor1, valor2);
            default -> IO.print("Saindo...");
        }

    } while (op > 0 && op < 5);
}
