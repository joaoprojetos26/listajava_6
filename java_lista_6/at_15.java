package java_lista_6;

import java.util.Scanner;

public class at_15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("coloque a senha ");
        int senha;
        do {
            senha = sc.nextInt();
            if (senha != 1234){
                System.out.println("senha invalida digite novamente");
        }
        }while (senha!=1234);
        System.out.println("senha correta");
        sc.close();
    }
}
