package controlegastos.modelo;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.HashMap;

public class Conta {

    // Contador Global dos Códigos das Contas
    private static int contas = 0;

    private final int codigo;
    private Titular titular;
    private HashMap<Integer, Transacao> transacoes;
    private BigDecimal saldo;

    public Conta(Titular titular) {
        this.titular = titular;
        this.transacoes = new HashMap<>();
        this.saldo = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_EVEN);
        this.codigo = contas++;
    }

    private void atualizarSaldo (BigDecimal valor) {
        this.saldo = this.saldo.add(valor);
    }

    public void adicionarTransacao (Transacao transacao) {
        transacao.validarTransacao();

        atualizarSaldo(transacao.getValor());
        transacoes.put(transacao.getID(), transacao);
    }

    public void removerTransacao (Transacao transacao) {
        transacao.validarTransacao();

        atualizarSaldo(transacao.getValor());
        transacoes.remove(transacao.getID());
    }

    // GETTERS
    public int getCodigo() {
        return codigo;
    }
    public Titular getTitular() {
        return titular;
    }
    public BigDecimal getSaldo () {
        return saldo;
    }
    public HashMap<Integer, Transacao> getTransacoes () {
        return transacoes;
    }

    // SETTERS
    public void setTitular(Titular titular) {
        this.titular = titular;
    }
}
