package java_lista_6;

import java.util.Scanner;

public class at_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Insira números até digitar 0 e faremos a soma dos números multiplos de 3");
        int num1;
        int num2=0;
        do {
            num1=sc.nextInt();
            if (num1%3==0){
                num2=num1+num2;
            }
        }while (num1!=0);
        System.out.println(num2);
    }
}
