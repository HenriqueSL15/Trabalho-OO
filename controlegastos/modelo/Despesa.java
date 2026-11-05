package controlegastos.modelo;

import java.util.List;

public class Despesa extends Transacao {

    private static final List<String> categorias = List.of("Moradia", "Luz", "Água", "Comunicações", "Alimentação", "Transporte", "Saúde", "Educação", "Lazer", "Outras despesas");

    public Despesa(String nome, String descricao, String valor, String categoria) {
        super(nome, descricao, valor, categoria);
    }

    @Override
    public boolean planoDeContas(String categoria) {
        return categorias.contains(categoria);
    }

}
