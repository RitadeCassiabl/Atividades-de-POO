import java.util.Scanner;

public static String ImparPar(int x){
        String resultado;

        if(x % 2 == 0){
           resultado = "O número é par";
        } else {
                resultado = "O número é ímpar";
        }
        return resultado;
}

void main(){

        Scanner sc = new Scanner(System.in);

        IO.print("Digite um número inteiro aleatório: ");
        int valor = sc.nextInt();

        IO.print(ImparPar(valor));
}
