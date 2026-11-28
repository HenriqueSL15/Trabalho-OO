package controlegastos.app;

import controlegastos.modelo.*;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {

        Transacao t1 = new Receita("Empresa Alfa Ltda.", "A", new BigDecimal("3500.00"), "Salários");
        Transacao t2 = new Despesa("Companinha de Energia", "B", new BigDecimal("180.50"), "Luz");
        Transacao t3 = new Despesa("Supermercado Bom Preço", "C", new BigDecimal("650.00"), "Alimentação");
        Transacao t4 = new Receita("João Silva (Cliente)", "D", new BigDecimal("800.00"), "Honorários");
        Transacao t5 = new Despesa("Operadora Conecta", "E", new BigDecimal("119.90"), "Comunicações");

        Titular titular = new Titular("Gabriel Lemos", "252024671");
        Conta conta = new Conta(titular);



    }
}