package controlegastos.modelo;

import java.math.BigDecimal;

public class Receita extends Transacao {

    public Receita(String nome, String descricao, BigDecimal valor, String categoria) {
        super(nome, descricao, valor, categoria);
    }
}
