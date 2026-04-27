package java_lista_6;

import java.util.Scanner;

public class at_13 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite algum número se digitar 0 o progama ira parar no final mostraremos a quantidade de números digitados a soma total e a media");
        double num;
        double soma=0;
        double cont=0;
        do {
            num= sc.nextDouble();
            soma=num+soma;
           if (num!=0){cont=cont+1;}
        }while (num!=0);
        System.out.println("Quantidade de números digitados: "+cont);
        System.out.println("Soma total dos números: "+soma);
        System.out.println("Media dos números: "+soma/2);
        sc.close();
    }
}
