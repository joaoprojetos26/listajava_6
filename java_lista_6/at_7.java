package java_lista_6;

import java.util.Scanner;

public class at_7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("digite 8 números e diremos quantos são maiores que 50");
        int num;
        int cont1=0;
        int cont3=0;
        do {
            num=sc.nextInt();
            if (num>50) {
                cont3=cont3+1;
            }
            cont1=cont1+1;
        }while (cont1<8);
        System.out.println("Números maiores que 50: "+cont3);
        sc.close();
    }
}
