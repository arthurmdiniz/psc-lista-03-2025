import java.util.Scanner;

public class Lista03_E2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        float total_compra, total_pago, troco;
        int nota50, nota20, nota10, nota5, nota2, nota1;
        
        System.out.print("Informe o total da compra: R$");
        total_compra = scanner.nextFloat();

        System.out.print("Informe o total pago: R$");
        total_pago = scanner.nextFloat();

        if (total_pago < total_compra) {
            System.out.print("O valor pago é inferior ao valor da compra. Faltam R$ " + (total_compra - total_pago) + ".");

        } else if (total_pago > total_compra) {
            troco = total_pago - total_compra;
            System.out.print("Troco: R$ " + troco + ". \n");

            nota50 = (int) (troco / 50);
            troco = troco % 50;
            nota20 = (int) (troco / 20);
            troco = troco % 20;
            nota10 = (int) (troco / 10);
            troco = troco % 10;
            nota5 = (int) (troco / 5);
            troco = troco % 5;
            nota2 = (int) (troco / 2);
            troco = troco % 2;
            nota1 = (int) (troco / 1);
            troco = troco % 1;
            System.out.println("Notas R$50,00: " + nota50);
            System.out.println("Notas R$20,00: " + nota20);
            System.out.println("Notas R$10,00: " + nota10);
            System.out.println("Notas R$5,00: " + nota5);
            System.out.println("Notas R$2,00: " + nota2);
            System.out.println("Notas R$1,00: " + nota1);
        } else {
            System.out.print("Sem troco para esta compra.");
        }



        //sempre fechar scanner
        scanner.close();
    }
}