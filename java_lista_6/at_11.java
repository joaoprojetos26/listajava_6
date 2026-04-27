package java_lista_6;

import java.util.Scanner;

public class at_11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite um valor e aumentaremos 5% até dar 1000 e diremos quastas repetições fora necessárias");
        double num;
        double cont=0;
        num= sc.nextDouble();
        do {
            cont=cont+1;
            if (num<1000){
               num=num*1.05;
            }
        }while (num<1000);
        System.out.println("Número final: "+num);
        System.out.println("Repetições necessárias: "+cont);
        sc.close();
    }
}
