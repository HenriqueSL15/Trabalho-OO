package controlegastos.modelo;

import java.math.BigDecimal;
import java.math.RoundingMode;
import controlegastos.excecoes.*;

public class Conta {

    // Contador Global dos Códigos das Contas
    private static int contas = 1;

    private final int codigo;
    private Titular titular;
    private Extrato extrato;
    private BigDecimal saldo;

    public Conta(Titular titular) {
        this.titular = titular;
        this.extrato = new Extrato();
        this.saldo = BigDecimal.ZERO.setScale(2, RoundingMode.HALF_EVEN);
        this.codigo = contas++;
    }

    public void registrarReceita (String nome, String descricao, String categoria, BigDecimal valor) {
        Transacao receita = new Receita(nome, descricao, categoria, valor);
        adicionarTransacao(receita);
    }


    public void registrarDespesa (String nome, String descricao, String categoria, BigDecimal valor) {
        Transacao despesa = new Despesa(nome, descricao, categoria, valor);
        adicionarTransacao(despesa);
    }

    public void adicionarTransacao (Transacao transacao) {
        extrato.adicionar(transacao);
        aplicarValorAoSaldo(transacao.efeitoNoSaldo());
    }

    public void aplicarValorAoSaldo (BigDecimal valor) {
        saldo = saldo.add(valor).setScale(2, RoundingMode.HALF_EVEN);
    }

    public void removerTransacao (Transacao transacao) {
        extrato.remover(transacao.getID());
        aplicarValorAoSaldo(transacao.efeitoNoSaldo().negate());
    }

    public void removerTransacao (int ID) {
        BigDecimal valorDaTransacao = extrato.remover(ID);
        aplicarValorAoSaldo(valorDaTransacao.negate());
    }

    public void imprimirExtrato () {
        extrato.imprimir();
    }

    // GETTERS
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
