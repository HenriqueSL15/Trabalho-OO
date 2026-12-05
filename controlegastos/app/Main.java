package controlegastos.app;

import java.util.Scanner;

import controlegastos.view.MenuPrincipal;
import controlegastos.servico.Menu;

public class Main {
    public static void main(String[] args) {

        Scanner s = new Scanner(System.in);

        // Polimorfismo por inclusão
        Menu mp = new MenuPrincipal(s);
        mp.menu();
    }
}