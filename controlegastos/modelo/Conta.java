package controlegastos.modelo;

import controlegastos.excecoes.*;
import controlegastos.servico.Validador;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public class Conta {

    // Contador Global dos Códigos das Contas
    private static int contas = 1;

    private final int codigo;
    private Titular titular;
    private Extrato extrato;
    private BigDecimal saldo;

    public Conta(Titular titular) {
        this.titular = Validador.validarTitular(titular);
        this.extrato = new Extrato();
        this.saldo = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_EVEN);
        this.codigo = contas++;
    }

    private BigDecimal formatarValor (BigDecimal valor) {
        return valor.setScale(2, RoundingMode.HALF_EVEN);
    }
    private void aplicarValorAoSaldo (BigDecimal valor) {
        this.saldo = formatarValor(this.saldo.add(valor));
    }

    public void adicionarTransacao(Transacao transacao) {
        Objects.requireNonNull(transacao, "O argumento é uma referência nula!");

        BigDecimal novoSaldo = formatarValor(this.saldo.add(transacao.efeitoNoSaldo()));
        if (novoSaldo.compareTo(BigDecimal.ZERO) < 0) {
            throw new SaldoInsuficienteException("Saldo insuficiente para registrar esta transação.");
        }

        extrato.adicionar(transacao);
        aplicarValorAoSaldo(transacao.efeitoNoSaldo());
    }
    

    public void atualizarValorTransacao(Transacao t, BigDecimal v){
        BigDecimal novoSaldo;
        Validador.validarValor(v);

        if (t.getTipoDeCategoria() == TipoDeCategoria.DESPESA) {
            novoSaldo = getSaldo().add(t.getValor().subtract(v));
        } else {
            novoSaldo = getSaldo().subtract(t.getValor()).add(v);
        }

        if (novoSaldo.signum() < 0) {
            throw new SaldoInsuficienteException("Essa alteração deixará o saldo negativo: -R$" + novoSaldo.toPlainString().replace("-", ""));
        }

        t.alterarValor(v);
        this.saldo = formatarValor(novoSaldo);
    }

    // Polimorfismo de sobrecarga
    public void removerTransacao (Transacao transacao) {
        Objects.requireNonNull(transacao, "O argumento é uma referência nula!");

        BigDecimal novoSaldo = formatarValor(this.saldo.add(transacao.efeitoNoSaldo().negate()));
        if (novoSaldo.compareTo(BigDecimal.ZERO) < 0) {
            throw new SaldoInsuficienteException("A remoção dessa transação deixaria o saldo negativo");
        }
        extrato.remover(transacao);
        this.saldo = novoSaldo;
    }

    // Polimorfismo de sobrecarga
    public void removerTransacao (int id) {
        Transacao transacao = extrato.buscarPorID(id);
        if (transacao == null) {
            throw new IllegalArgumentException("Transação com ID " + id + " não encontrada nessa conta");
        }
        removerTransacao(transacao);
    }

    public Transacao buscarTransacaoPorID (int id) {
        return extrato.buscarPorID(id);
    }
    public void imprimirExtrato () {
        extrato.imprimir(this);
    }
    public int getCodigo() {
        return codigo;
    }
    public Titular getTitular() {
        return titular;
    }
    public Extrato getExtrato() {
        return extrato;
    }
    public BigDecimal getSaldo() {
        return saldo;
    }
}
