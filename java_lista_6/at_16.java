package java_lista_6;

import java.util.Scanner;

public class at_16 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite números o sistema ira parar quando digitar 0 e diremos quantos números estão entre 10 e 50");
        double num;
        int cont=0;
        do {
            num= sc.nextDouble();
            if (num>10 && num<50){
                cont=cont+1;
            }
        }while (num!=0);
        System.out.println("Quantidade de números digitados entre 10 e 50: " +cont);
        sc.close();
    }
}
