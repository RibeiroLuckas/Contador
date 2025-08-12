package Contador;

//Contador.java
public class Contador {

 public static void main(String[] args) {
     try {
         // Verifica se dois argumentos foram passados
         if (args.length < 2) {
             System.out.println("Por favor, informe dois números inteiros como parâmetros.");
             return;
         }

         int primeiroNumero = Integer.parseInt(args[0]);
         int segundoNumero = Integer.parseInt(args[1]);

         if (primeiroNumero >= segundoNumero) {
             throw new ParametrosInvalidosException("O segundo parâmetro deve ser maior que o primeiro");
         }

         int diferenca = segundoNumero - primeiroNumero;

         for (int i = 1; i <= diferenca; i++) {
             System.out.println("Imprimindo o número " + i);
         }

     } catch (ParametrosInvalidosException e) {
         System.out.println("Erro: " + e.getMessage());
     } catch (NumberFormatException e) {
         System.out.println("Por favor, informe apenas números inteiros válidos.");
     }
 }
}