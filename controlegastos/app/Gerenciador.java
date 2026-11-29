package controlegastos.app;

import controlegastos.modelo.*;
import controlegastos.servico.Leitor;
import controlegastos.servico.Validador;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Scanner;


public class Gerenciador {

    private HashMap<Integer, Conta> contas;
    private Scanner s;

    public Gerenciador(HashMap<Integer, Conta> contas, Scanner s) {
        this.s = s;
        this.contas = contas;
    }

    public void criarConta() {
        String cpf = Leitor.ler("Digite o CPF:", s, Validador::validarCPF);

        String nome = Leitor.ler("Digite o nome:", s, Validador::validarNome);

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

    public void registrarTransacao(Conta conta, String nome, String descricao, TipoDeCategoria tipoDeCategoria,
            Categoria categoria, BigDecimal valor) {
        Transacao transacao = criarTransacao(nome, descricao, tipoDeCategoria, categoria, valor);
        conta.adicionarTransacao(transacao);
    }

    public void exibirExtrato() {
        int id = Leitor.ler("Digite o id da pessoa que quer ver o extrato:", s, Validador::validarOpcao);

        Conta c = buscarPorConta(id);

        if (c == null) {
            System.out.println("Essa conta não existe!");
            return;
        }

        c.imprimirExtrato();
    }




}
