package controlegastos.modelo;

import java.math.BigDecimal;

public class Receita extends Transacao {

    public Receita(String nome, String descricao, Categoria categoria, BigDecimal valor) {
        super(nome, descricao, categoria, valor, TipoDeCategoria.RECEITA);
    }

    @Override
    BigDecimal efeitoNoSaldo() {
        return getValor();
    }
}
