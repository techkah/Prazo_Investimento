/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package calculo_prazo;
import java.util.Scanner;
/**
 *
 * @author user
 */
public class Calculo_prazo {
    public static void main(String[] args) {
        
        /*Declara a variável*/
        double inv, lq, pz;
        
        /*Armazena a Entrada de dados*/
        Scanner Entrada = new Scanner (System.in);       
        
        /*Imprime uma mensagem para o usuário e guarda o valor na variável*/
        System.out.println("Digite o investimento total do projeto: ");
        inv = Entrada.nextDouble();
        
        System.out.println("Digite o lucro líquido mensal esperado com o projeto: ");
        lq = Entrada.nextDouble();
        
        /*Processamento e arredonda o valor*/
        pz = Math.ceil(inv/lq);
        
        /*Imprime mensagem com a soma do processamento*/
        System.out.println("O prazo de retorno do investimento é em " +pz+ " meses");  
     
    }
    
}
