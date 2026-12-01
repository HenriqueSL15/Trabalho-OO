package controlegastos.modelo;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Extrato {

    public List<Transacao> transacoes = new ArrayList<>();

    public void adicionar (Transacao transacao) {
        if (transacoes == null) {
            throw new NullPointerException("O argumento é uma referência nula!");
        }
        transacoes.add(transacao);
    }

    public BigDecimal remover (int ID) {
        Transacao transacao = buscarPorID(ID);
        remover(transacao);
        return transacao.efeitoNoSaldo();
    }

    public BigDecimal remover (Transacao transacao) {
        if (transacao == null) {
            throw new NullPointerException("O argumento é uma referência nula!");
        }

        transacoes.remove(transacao);
        return transacao.efeitoNoSaldo();
    }

    public Transacao buscarPorID (int ID) {
        for (Transacao transacao : transacoes) {
            if (transacao.getID() == ID) {
                return transacao;
            }
        }
        return null;
    }

    public void imprimir (Conta c) {
        System.out.println("============ EXTRATO - " + c.getTitular().getNome() + "==================");
        System.out.println("ID - TIPO - NOME - CATEGORIA - VALOR");
        for (Transacao t : transacoes) {
            System.out.println(t.getID() + " " + t.getTipoDeCategoria() + " " + t.getNome() + " " + t.getDescricao()
                    + " " + t.getCategoria() + " " + t.getValor());
        }
        System.out.println("SALDO FINAL: "+ c.getSaldo());
    }
}
