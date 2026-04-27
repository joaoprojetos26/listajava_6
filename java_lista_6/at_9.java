package java_lista_6;

import java.util.Scanner;

public class at_9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Isira números e diremos quantos números tem entrem 20 e 80 para parar o progama digite 0");
        double num;
        int cont=0;
        do {
            num= sc.nextDouble();
            if (num>20 && num<80){
                cont=cont+1;
            }
        }while (num!=0);
        System.out.println("A "+cont+" números entre 20 e 80.");
    }
}
