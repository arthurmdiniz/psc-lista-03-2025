import java.util.Scanner;
import java.lang.Math;
import java.util.Random;

public class Lista03_E6 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random rand = new Random();

        int num1, num2, aleatorio, maior, menor, resto;


        System.out.print("Informe o primeiro número: ");
        num1 = scanner.nextInt();   

        System.out.print("Informe o segundo número: ");
        num2 = scanner.nextInt();

        aleatorio = rand.nextInt();

        maior = Math.max(num1, num2);
        menor = Math.min(num1, num2);
        resto = aleatorio % 2;

        System.out.println("O maior número digitado é: " + maior);
        System.out.println("O menor número digitado é: " + menor);
        if (resto == 0) {
            System.out.println("O número aleatório gerado foi: "+ aleatorio + " que é par.");
        } else {
            System.out.println("O número aleatório gerado foi: "+ aleatorio + " que é impar.");
        }

        //sempre fechar scanner
        scanner.close();               
    }
}

