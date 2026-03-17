/*import java.util.Scanner;
import java.util.InputMismatchException;

public class Calculadora {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double num1 = 0, num2 = 0;
        boolean entradaValida = false;

        System.out.println("=== Calculadora Robusta v1.0 ===");

        // Loop para garantir que o usuário digite números válidos
        while (!entradaValida) {
            try {
                System.out.print("Digite o primeiro número: ");
                num1 = scanner.nextDouble();

                System.out.print("Digite o segundo número: ");
                num2 = scanner.nextDouble();

                entradaValida = true; // Se chegou aqui, os números são válidos
            } catch (InputMismatchException e) {
                System.err.println("Erro: Por favor, digite apenas números (use vírgula para decimais).");
                scanner.nextLine(); // Limpa o buffer do teclado
            }
        }

        double soma = num1 + num2;
        System.out.println("\nResultado da Soma: " + soma);
        System.out.println("Operação finalizada com sucesso!");
        
        scanner.close();
    }
}

 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calculadora.java;

/**
 *
 * @author rony
 */
public class CalculadoraJava {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
    }
    
}
