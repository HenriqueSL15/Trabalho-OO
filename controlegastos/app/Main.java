package controlegastos.app;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        A gC = new A(input);

        gC.criarConta();



    }
}