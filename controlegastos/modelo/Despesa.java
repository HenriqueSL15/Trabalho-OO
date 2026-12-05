package controlegastos.modelo;

import java.math.BigDecimal;

public class Despesa extends Transacao {

    public Despesa(String nome, String descricao, Categoria categoria, BigDecimal valor) {
        super(nome, descricao, TipoDeCategoria.DESPESA, categoria, valor);
    }

    // Polimorfismo de sobrescrita
    @Override
    public BigDecimal efeitoNoSaldo() {
        return getValor().negate();
    }
}
