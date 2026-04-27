package java_lista_6;

import java.util.Scanner;

public class at_19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Insira números e faremos a media dos números maiores que 100 para parar o progama digite 0");
        double num;
        double soma=0;
        do {
            num= sc.nextDouble();
            if (num>100){
                soma=num+soma;
            }
        }while (num!=0);
        System.out.println("Media : "+soma/2);
        sc.close();
    }
}
