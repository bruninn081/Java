package EstruturaDeRepeticao;

import java.util.Scanner;

public class enquanto {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);

        int contador = 0;
        int v = sc.nextInt();

        while (v != 0) {
            contador += v;
        }

        System.out.println(contador);

        sc.close();
    }
}
