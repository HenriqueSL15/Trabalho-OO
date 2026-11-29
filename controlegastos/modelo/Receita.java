package controlegastos.modelo;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;

public class Receita extends Transacao {

    public Receita(String nome, String descricao, String categoria, BigDecimal valor) {
        super(nome, descricao, categoria, valor, TipoDeCategoria.RECEITA);
    }

    @Override
    BigDecimal efeitoNoSaldo() {
        String valor = getValor().toPlainString();
        return new BigDecimal(valor);
    }
}
