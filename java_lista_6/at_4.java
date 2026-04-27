package java_lista_6;

import java.util.Scanner;

public class at_4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num1;
        int num2=0;
        do {
            num1=sc.nextInt();
            if (num1>0){
                num2=num1+num2;
                System.out.println(num2);
            }
        }while (num1>0);
        System.out.println("Media dos números: "+num2/2);
        sc.close();
    }
}
