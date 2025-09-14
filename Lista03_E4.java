import java.util.Scanner;
import java.lang.Math;

public class Lista03_E4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int operacao;
        float raio, perimetro, area, volume;


        System.out.print("Operações existentes: \n"
                         + "1 - Calcular e imprimir o perímetro do círculo. \n"
                         + "2 - Calcular e imprimir a área do círculo. \n"
                         + "3 - Calcular e imprimir o volume da esfera.\n"
                         + "Informe Operação: ");
        operacao = scanner.nextInt();


        if (operacao < 1 || operacao > 3) {
            System.out.print("Operação inválida, a aplicação será encerrada.");
            scanner.close(); 
        }else if (operacao == 1){
            System.out.print("Informe o valor do raio: ");
            raio = scanner.nextFloat();
            //Perímetro de um círculo: 2 π r
            perimetro = 2 * (float)Math.PI * raio;
            System.out.printf("O perímetro do círculo é: %.2f", perimetro);
        } else if (operacao == 2) {
            System.out.print("Informe o valor do raio: ");
            raio = scanner.nextFloat();
            //Área de um círculo: π r²                
            area = (float)Math.PI * raio * raio;
            System.out.printf("A área do círculo é: %.2f", area);
        } else if (operacao == 3) {
             System.out.print("Informe o valor do raio: ");
            raio = scanner.nextFloat();
            //Volume de uma esfera: (4/3) π r³ em que π = 3,141592 e r é o raio da circunferência.
            volume = (4.0f/3.0f) * (float)Math.PI * raio * raio * raio;
            System.out.printf("O volume da esfera é: %.2f", volume);
        } 
        

        
        
        //sempre fechar scanner
        scanner.close();

    }
}