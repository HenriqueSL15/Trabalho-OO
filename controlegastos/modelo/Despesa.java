package controlegastos.modelo;

import java.math.BigDecimal;

public class Despesa extends Transacao {

    public Despesa(String nome, String descricao, BigDecimal valor, String categoria) {
        super(nome, descricao, valor, categoria);
    }
}
