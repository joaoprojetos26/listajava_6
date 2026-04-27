package java_lista_6;

import java.util.Scanner;

public class at_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite um número limite inteiro");
      int num1= sc.nextInt();
      int num2;
      int num3=0;
      do {
          System.out.println("Digite um número inteiro para a soma até ultrapassar o limite");
          num2= sc.nextInt();
          num3=num2+num3;
      }while (num1>num3);
        System.out.println("Soma total: "+num3);
        sc.close();
    }
}
