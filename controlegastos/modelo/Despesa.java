package controlegastos.modelo;

import java.math.BigDecimal;

public class Despesa extends Transacao {

    public Despesa(String nome, String descricao, Categoria categoria, BigDecimal valor) {
        super(nome, descricao, categoria, valor, TipoDeCategoria.DESPESA);
    }

    @Override
    BigDecimal efeitoNoSaldo() {
        return getValor().negate();
    }
}
