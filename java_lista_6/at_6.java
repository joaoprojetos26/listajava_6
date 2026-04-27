package java_lista_6;

import java.util.Scanner;

public class at_6 {
    static void main() {
    Scanner sc = new Scanner(System.in);
    int numdigitado = 1;
    int nummaior = 0;
    int nummenor = sc.nextInt();
    do {
        numdigitado = sc.nextInt();
        if (numdigitado > nummaior ){
            nummaior = numdigitado;
        }
        if (numdigitado != 0) {
            if (numdigitado < nummaior && numdigitado < nummenor) {
                nummenor = numdigitado;
            }
        }
        if (numdigitado == 0){
            break;
        }
    } while (true);{
    }
    System.out.println(nummaior + " e "+ nummenor);
        sc.close();
}
}
