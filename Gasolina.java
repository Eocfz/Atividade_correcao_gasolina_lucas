package Java.Correçao; // Corrigido o nome do pacote (removido caractere especial)

import java.util.Scanner;

public class Gasolina {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        double precoalcool = 1.90; // Alterado para double (primitive type)
        double precogasolina = 2.50; // Alterado para double
        
        System.out.println("================================ Posto de combustivel ================================");
        System.out.println("Informe o tipo de combustivel: (A-Alcool, G-Gasolina: ) ");
        String tipo = input.nextLine().trim().toUpperCase();
        
        System.out.println("Informe a quantidade de litros: ");
        double litros = input.nextDouble(); // Alterado para double

        if (tipo.equals("A")) {
            // Alcool
            double descontoalcool;
            if (litros <= 20) {
                descontoalcool = 0.03;
            } else {
                descontoalcool = 0.05;
            }
            double valorsemdescontoalcool = litros * precoalcool;
            double valorcomdescontoalcool = valorsemdescontoalcool * (1 - descontoalcool); // Corrigido cálculo
            
            System.out.println("\n============================ Nota Fiscal ============================");
            System.out.printf("Combustivel: Alcool%nLitros: %.2f%nValor sem desconto: R$ %.2f%nValor com desconto: R$ %.2f%nDesconto aplicado: %.1f%%%n", 
                litros, valorsemdescontoalcool, valorcomdescontoalcool, descontoalcool * 100);
                
        } else if (tipo.equals("G")) {
            // Gasolina
            double descontogasolina;
            if (litros <= 20) {
                descontogasolina = 0.04;
            } else {
                descontogasolina = 0.06;
            }
            double valorsemdescontogasolina = litros * precogasolina;
            double valorcomdescontogasolina = valorsemdescontogasolina * (1 - descontogasolina); // Corrigido cálculo
            
            System.out.println("\n============================ Nota Fiscal ============================");
            System.out.printf("Combustivel: Gasolina%nLitros: %.2f%nValor sem desconto: R$ %.2f%nValor com desconto: R$ %.2f%nDesconto aplicado: %.1f%%%n", 
                litros, valorsemdescontogasolina, valorcomdescontogasolina, descontogasolina * 100);
        } else {
            System.out.println("Tipo de combustivel invalido. Use A para Alcool ou G para Gasolina.");
        }
        
        input.close(); // Movido para fora do bloco else
    }
}