package controlegastos.modelo;

import java.math.BigDecimal;
import java.math.RoundingMode;
import controlegastos.excecoes.*;

public class Conta {

    // Contador Global dos Códigos das Contas
    private static int contas = 0;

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
