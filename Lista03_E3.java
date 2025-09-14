import java.util.Scanner;
import java.lang.Math;

public class Lista03_E3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int a,b,c, delta;

        System.out.print("Informe o valor de A: ");
        a = scanner.nextInt();
        System.out.print("Informe o valor de B: ");
        b = scanner.nextInt();
        System.out.print("Informe o valor de C: ");
        c = scanner.nextInt();

        if ((a == 0) && (b == 0) && (c != 0)) {
            System.out.print("Coenficientes informados incorretamente.");
        } else if ((a == 0) && (b != 0)) {
            System.out.print("Essa é uma equação de primeiro grau: " + (-c/b));
        } else  {
            delta = (b * b) - 4 * a * c;
            if (delta < 0) {
                System.out.print("A equação não possui raízes reais.");
            } else if (delta == 0) {
                System.out.print("Esta equação pussí duas raízes reais iguais: " + (-b/(2*a)));
            } else {
                System.out.print("A equação possui duas raízes reais: " + ((-b + Math.sqrt(delta))/(2*a)) + " e " + ((-b - Math.sqrt(delta))/(2*a)));
            }
        }
        
        
        
        
        //sempre fechar scanner
        scanner.close();

    }
}