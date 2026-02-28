import java.util.Scanner;

public class PermissaoDirigir {



    public static void main(String[] args) {
        System.out.print("Digite sua idade: ");

        Scanner entrada =  new Scanner(System.in);
        int idade = entrada.nextInt();

         if(idade > 17){
            System.out.println("Já pode dirigir!");
         }else{
            System.out.println("Peça carona ou vá de ônibus!");    
    }
 }
}
