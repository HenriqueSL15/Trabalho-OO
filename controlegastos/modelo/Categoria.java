package controlegastos.modelo;

import java.util.HashMap;

public class Categoria {
    private static HashMap<Integer, String> categorias = new HashMap<>();

    public static HashMap<Integer, String> getCategorias(){
        return categorias;
    }

}
