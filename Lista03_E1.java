import java.util.Scanner;

public class Lista03_E1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        int num1, num2, num3, maior, menor;
        float media;
        
        System.out.print("Informe o primeiro número: ");
        num1 = scanner.nextInt();

        System.out.print("Informe o segundo número: ");
        num2 = scanner.nextInt();

        System.out.print("Informe o terceiro número: ");
        num3 = scanner.nextInt();

        media = (num1 + num2 + num3) / 3.0f;
        maior = Math.max(num1, Math.max(num2, num3));
        menor = Math.min(num1, Math.min(num2, num3));

        System.out.printf("A média dos números informados é [%.2f].%n", media);
        System.out.printf("O maior número informado é [%d].%n", maior);
        System.out.printf("O menor número informado é [%d].%n", menor); 

        
        //sempre fechar scanner
        scanner.close();
    }
}