package controlegastos.servico;

import java.util.Scanner;
import java.util.function.Function;

public class Leitor {

    public static <T> T ler(String message, Scanner s, Function<String, T> conversor) {
        while (true) {
            if(message != null) System.out.println(message);
            String entrada = s.nextLine().trim();
            try {
                return conversor.apply(entrada);
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }
        }
    }
}