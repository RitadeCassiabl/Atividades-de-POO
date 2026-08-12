import java.util.Scanner;

public static void FahrenheitCelsius(float f) {
    float c;
    c = 5 * ((f - 32) / 9);
    System.out.printf("\nValor convertido de fahrenheit para celsius: %f\n", c);
}

public static void KelvinCelsius(float k) {
    float c;
    c = (k - 273);
    System.out.printf("\nValor convertido de kelvin para celsius: %f\n", c);
}

void main() {

    Scanner sc = new Scanner(System.in);

    int op;
    float fahrenheit, kelvin;

    do {
        IO.print("\nEscolha a operação: \n");
        IO.print("1 - Informar temperatura em Fahrenheit\n");
        IO.print("2 - Informar temperatura em Kelvin\n");
        IO.print("0 - Sair\n");
        op = sc.nextInt();

        switch (op) {
            case 1 -> {
                IO.print("\nDigite o valor da temperatura em fahrenheit: ");
                fahrenheit = sc.nextFloat();
                FahrenheitCelsius(fahrenheit);
            }
            case 2 -> {
                IO.print("\nDigite o valor da temperatura em kelvin: ");
                kelvin = sc.nextFloat();
                KelvinCelsius(kelvin);
            }
            default -> IO.print("Saindo ....");
        }

    } while (op > 0 && op <=2);

}
