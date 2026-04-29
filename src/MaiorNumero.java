import java.util.Scanner;

public class MaiorNumero {
    public static void main (String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite um número inteiro");
        int numero1 = scanner.nextInt();
        System.out.println("Digite o segundo número inteiro");
        int numero2 = scanner.nextInt();
        scanner.close();
        if (numero2>numero1){
            System.out.println("O maior número é "+numero2);
        } else if (numero2< numero1) {
            System.out.println("O maior número é "+numero1);
        } else {
            System.out.println("Os números são iguais!");
        }

    }
}
