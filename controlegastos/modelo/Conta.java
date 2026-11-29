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
        saldo = saldo.add(valor);
    }

    public void removerTransacao (Transacao transacao) {
        extrato.remover(transacao.getID());
        aplicarValorAoSaldo(transacao.efeitoNoSaldo());
    }

    public void removerTransacao (int ID) {
        BigDecimal valorDaTransacao = extrato.remover(ID);
        aplicarValorAoSaldo(valorDaTransacao);
    }

    public void imprimirExtrato () {
        extrato.imprimir();
    }

    // GETTERS
    public static int getContas() {
        return contas;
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

    // SETTERS
    public void definirTitular(Titular titular) {
        this.titular = titular;
    }
}
