package java_lista_6;

import java.util.Scanner;

public class at_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Insira números inteiros");
        int num1;
        int num2=0;
        do {
            num1= sc.nextInt();
            if (num1>10) {
               num2=num2+1;
            }
        }while (num1!=0);
        System.out.println("Números acima de 10: "+num2);
        sc.close();
    }
}
