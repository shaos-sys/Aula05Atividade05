
// Hélio Cassimiro de Souza Neto
// Matrícula: 1261940735

import java.util.Scanner;

public class App {
     public static void main(String[] args) throws Exception {
     Scanner scan = new Scanner(System.in);

     int num = 1;
     int soma = 0;

         while (num != 0) {
         System.out.print("Digite um número (0 para encerrar): ");
         num = scan.nextInt();
         soma = soma + num; 

         if (num == 0) {                 
         System.out.println("Soma total: " + soma); 
         scan.close();
         
   }            
  }        
 }   
}
