package java_lista_6;

import java.util.Scanner;

public class at_18 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("digite 10 numeros por favor");
        int num;
        int cont1=0;
        int cont2=0;
        int cont3=0;
        do {
            num=sc.nextInt();
            if (num<20){
                cont2=cont2+1;
            }
            if (num>50) {
                cont3=cont3+1;
            }
            cont1=cont1+1;
        }while (cont1<10);
        System.out.println("Números menores que 20: "+cont2);
        System.out.println("Números maiores que 50: "+cont3);
        sc.close();
    }
}
