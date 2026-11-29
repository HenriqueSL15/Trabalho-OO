package controlegastos.app;

import controlegastos.modelo.*;

import java.math.BigDecimal;
import java.util.HashMap;

public class Gerenciador {

    private HashMap<Integer, Conta> contas;

    public Gerenciador(HashMap<Integer, Conta> contas) {
        this.contas = contas;
    }

    public void criarConta (String nome, String cpf) {
        Conta conta = new Conta(new Titular(nome, cpf));
        contas.put(conta.getCodigo(), conta);
    }

    public Conta buscarPorConta (int ID) {
        if (contas.containsKey(ID)) {
            return contas.get(ID);
        }

        return null;
    }
    public Transacao buscarTransacaoPorID (int idTransacao) {
        for (Conta conta : contas.values()) {
            Transacao transacao = conta.getExtrato().buscarPorID(idTransacao);
            if (transacao != null) {
                return transacao;
            }
        }
        return null;
    }

    private Transacao criarTransacao (String nome, String descricao, TipoDeCategoria tipoDeCategoria, Categoria categoria, BigDecimal valor) {
        return switch (tipoDeCategoria) {
            case RECEITA -> new Receita(nome, descricao, categoria, valor);
            case DESPESA ->  new Despesa(nome, descricao, categoria, valor);
        };
    }

    public void registrarTransacao (Conta conta, String nome, String descricao, TipoDeCategoria tipoDeCategoria, Categoria categoria, BigDecimal valor) {
        Transacao transacao = criarTransacao(nome, descricao, tipoDeCategoria, categoria, valor);
        conta.adicionarTransacao(transacao);
    }




}
