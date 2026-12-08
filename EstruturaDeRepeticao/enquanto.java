package EstruturaDeRepeticao;

import java.util.Scanner;

public class enquanto {
    public static void main (String[] args) {
        Scanner sc = new Scanner(System.in);

        int soma = 0;
        int v = sc.nextInt();

        while (v != 0) {
            soma += v;
            v = sc.nextInt();
        }

        System.out.println(soma);

        sc.close();
    }
}
