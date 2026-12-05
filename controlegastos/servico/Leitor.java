package controlegastos.servico;

import controlegastos.excecoes.ControleGastosException;
import java.util.Scanner;
import java.util.function.Function;

public class Leitor {

    // Polimorfismo paramétrico
    public static <T> T ler(String message, Scanner s, Function<String, T> conversor) {
        while (true) {
            if(message != null) System.out.print(message);
            String entrada = s.nextLine().trim();
            try {
                return conversor.apply(entrada);
            } catch (ControleGastosException e) {
                System.out.println(e.getMessage());
            } catch(Exception e){
                System.out.println("Erro inesperado: " + e.getMessage());
            }
        }
    }
}