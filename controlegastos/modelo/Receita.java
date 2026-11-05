package controlegastos.modelo;

import java.util.List;

public class Receita extends Transacao {

    private static final List<String> categorias = List.of("Salários", "Honorários", "Rendimentos");

    public Receita(String nome, String descricao, String valor, String categoria) {
        super(nome, descricao, valor, categoria);
    }

    @Override
    public boolean planoDeContas(String categoria) {
        return categorias.contains(categoria);
    }

}
