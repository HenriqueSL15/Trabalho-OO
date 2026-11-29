package controlegastos.modelo;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import controlegastos.modelo.Transacao.TipoDeCategoria;

public class Extrato {

    public List<Transacao> transacoes = new ArrayList<>();

    public void adicionar (Transacao transacao) {
        transacoes.add(transacao);
    }

    public BigDecimal remover(int ID) {
        Transacao transacao = buscarPorID(ID);

        if (transacao == null) {
            System.out.println("Não há nenhuma transação com este ID na conta");
        }

        transacoes.remove(transacao);
        return transacao.efeitoNoSaldo();
    }
    
    private Transacao buscarPorID (int ID) {
        for (Transacao transacao : transacoes) {
            if (transacao.getID() == ID) {
                return transacao;
            }
        }
        return null;
    }

    public void imprimir () {

    }





}
