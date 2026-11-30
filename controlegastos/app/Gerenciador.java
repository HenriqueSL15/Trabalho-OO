package controlegastos.app;

import controlegastos.modelo.*;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Objects;

public class Gerenciador {

    private final HashMap<Integer, Conta> contas;

    public Gerenciador() {
        this.contas = new HashMap<>();
    }

    public void criarConta(String cpf, String nome) {
        Conta conta = new Conta(new Titular(nome, cpf));
        contas.put(conta.getCodigo(), conta);
    }

    public Conta buscarPorConta (int ID) {
        return contas.get(ID);
    }

    public Transacao buscarTransacaoPorID (int idTransacao) {
        for (Conta conta : contas.values()) {
            Transacao transacao = conta.buscarTransacaoPorID(idTransacao);
            if (transacao != null) {
                return transacao;
            }
        }
        return null;
    }

    private Transacao criarTransacao (String nome, String descricao, TipoDeCategoria tipoDeCategoria, Categoria categoria, BigDecimal valor) {
        if (tipoDeCategoria == null) {
            throw new IllegalArgumentException("O tipo de categoria não pode ser nulo");
        }
        return switch (tipoDeCategoria) {
            case RECEITA -> new Receita(nome, descricao, categoria, valor);
            case DESPESA -> new Despesa(nome, descricao, categoria, valor);
        };
    }

    public void registrarTransacao(Conta conta, String nome, String descricao, TipoDeCategoria tipoDeCategoria, Categoria categoria, BigDecimal valor) {
        Objects.requireNonNull(conta, "A referência para conta é nula!");
        Transacao transacao = criarTransacao(nome, descricao, tipoDeCategoria, categoria, valor);
        conta.adicionarTransacao(transacao);
    }

    public void exibirExtrato(int idConta) {
        Conta conta = buscarPorConta(idConta);
        if (conta == null) {
            throw new IllegalArgumentException("Conta com ID " + idConta + " não encontrada");
        }

        conta.imprimirExtrato();
    }

    public void listarContas () {
        System.out.println("==================== CONTAS ==================== ");
        for (Conta conta : contas.values()) {
            System.out.println("ID: " + conta.getCodigo() + " - Titular: " + conta.getTitular().getNome());
        }
    }
}
