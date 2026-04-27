package java_lista_6;

import java.util.Scanner;

public class at_20 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Coloque o valor de suas comras para parar de digitar insira 0 se você fizer uma compra acima de 500R$ ganhara um desconto de 10%");
        double num;
        double soma=0;
        do {
            num=sc.nextDouble();
            soma=num+soma;
        }while (num!=0);
        if (soma>500){
            System.out.println("Parabens você ganhou um desconto de 10%");
            soma=soma*0.90;
        }
        System.out.println("Valor total da compra: "+soma+"R$");
        sc.close();
    }
}
