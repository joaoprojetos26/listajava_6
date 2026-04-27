package java_lista_6;

import java.util.Scanner;

public class at_8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite números e diremos quantos deles são multiplos de 5 para parar o progama digite 0");
        double num;
        int cont=0;
        do {
            num=sc.nextDouble();
            if (num%5==0){
                cont=cont+1;
            }
        }while (num!=0);
        System.out.println("Existe "+cont+" números multiplos de 5");
        sc.close();
    }
}
