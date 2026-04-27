package java_lista_6;

import java.util.Scanner;

public class at_14 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double nota;
        System.out.println("Digite uma nota e diremos se ela é valida ou não o sistema continuara enquanto a nota for valida o progama continuara");
        do {
            nota= sc.nextDouble();
            if (nota>=0 && nota<=10){
                System.out.println("Nota digitada: "+nota);
            }
        }while (nota>=0 && nota<=10);
        System.out.println("Nota digitada invalida");
        sc.close();
    }
}
