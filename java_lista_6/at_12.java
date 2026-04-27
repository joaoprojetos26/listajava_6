package java_lista_6;

import java.util.Scanner;

public class at_12 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite um valor e dividiremos por 2 até dar 1 ou menos e diremos quastas repetições fora necessárias");
        double num;
        double cont=0;
        num= sc.nextDouble();
        do {
            cont=cont+1;
            if (num>1){
                num=num/2;
            }
        }while (num>1);
        System.out.printf("Número final:%.2f%n",num);
        System.out.println("Repetições necessárias: "+cont);
        sc.close();
    }
}
