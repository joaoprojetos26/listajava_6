package java_lista_6;

import java.util.Scanner;

public class at_17 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite números pares e faremos a soma para parar de digitar digite 0");
        int num;
        int soma=0;
        do {
            num=sc.nextInt();
            if(num%2==0){
                soma=num+soma;
            }
        }while (num!=0);
        System.out.println("Soma de todos os números pares: "+soma);
        sc.close();
    }
}
