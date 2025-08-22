package view;

import controller.Fibonacci;
import java.util.Scanner;

public class Main {
    public static void main(String args[])
    {
        Fibonacci fi = new Fibonacci();
        Scanner in = new Scanner(System.in);
        int input = 0;

        while (true) {
            System.out.println("Insira um número;");
            input = in.nextInt();

            if (input < 20 && input > 0) {
                in.close();
                break
            };
        }
        System.out.println("O valor da casa " + input + " da serie e " + fi.fibo(input));
    }
}
