package controlegastos.app;

import java.util.Scanner;

import controlegastos.view.MenuPrincipal;

public class Main {
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        MenuPrincipal mp = new MenuPrincipal(s);
        mp.menu();
    }
}