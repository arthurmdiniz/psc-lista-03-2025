import java.util.Scanner;
import java.lang.Math;

public class Lista03_E5 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        char operacao;
        float num1, num2, resultado = 0;

        System.out.print("Informe o primeiro número: ");
        num1 = scanner.nextFloat();

        System.out.print("Informe o segundo número: ");
        num2 = scanner.nextFloat();

        System.out.print("Informe a operação desejada (+, -, *, /, ^): ");
        operacao = scanner.next().charAt(0);
        
        if (operacao == '+') {
                resultado = num1 + num2;   
            } else if ( operacao == '-') {
                resultado = num1 - num2;
            } else if (operacao == '*') {  
                resultado = num1 * num2;
            } else if (operacao == '/') {
                if (num2 == 0) {
                    System.out.print("Divisão por zero não é permitida, a aplicação será encerrada.");
                } else {
                    resultado = num1 / num2;
                }
            }
            else if (operacao == '^') {
                resultado = (float)Math.pow(num1, num2);
            } else {
                System.out.print("Operação inválida, a aplicação será encerrada.");
                //sempre fechar scanner
                scanner.close(); 
                //return vai encerra a aplicação totalmente
                return;

            }

        System.out.printf("O resultado da operação é: %.2f", resultado);
        //sempre fechar scanner
        scanner.close();
           
    }
}

