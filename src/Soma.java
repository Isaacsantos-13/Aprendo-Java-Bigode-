import java.util.Scanner;
public class Soma {
    public static void main(String[]args){
        System.out.println("Programa Soma");

        Scanner entradaDados = new Scanner(System.in);

        System.out.println("Digite o primeiro Numero");
        int numero1 = entradaDados.nextInt();
        System.out.println("Digite o segundo Numero");
        int numero2 = entradaDados.nextInt();
        int soma = numero1 + numero2;
        System.out.println("A Soma dos numeros é : " + soma);

        entradaDados.close();
    }
}
