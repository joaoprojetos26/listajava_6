package java_lista_6;

import java.util.Scanner;

public class at_5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite um número e diremos o dobro dele para parar digite 0!");
        int num1;
        do {
           num1= sc.nextInt();
            System.out.println("O dobro do número é: "+num1*2);
        }while (num1!=0);
    }
}
