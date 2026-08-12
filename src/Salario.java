import java.util.Scanner;

public static void Imposto(float x){

    double result = 0;

    if(x <= 2000){
        IO.print("Isento de imposto");
    } else if(x > 2000 && x <= 3500){
        result =  x * 0.15;
        System.out.printf("Resultado do imposto a ser pago: %.2f", result);
    } else if(x > 3500 && x <= 5000){
        result = x * 0.22;
        System.out.printf("Resultado do imposto a ser pago: %.2f", result);
    } else {
        result = x * 0.30;
        System.out.printf("Resultado do imposto a ser pago: %.2f",result);
    }
}

void main() {

    Scanner sc = new Scanner(System.in);

    IO.print("Digite o valor do salário do funcionário: ");
    float salario = sc.nextFloat();

    Imposto(salario);

}
