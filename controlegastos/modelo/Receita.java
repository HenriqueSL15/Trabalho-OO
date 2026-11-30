package controlegastos.modelo;

import java.math.BigDecimal;

public class Receita extends Transacao {

    public Receita(String nome, String descricao, Categoria categoria, BigDecimal valor) {
        super(nome, descricao, TipoDeCategoria.RECEITA, categoria, valor);
    }

    @Override
    public BigDecimal efeitoNoSaldo() {
        return getValor();
    }
}
