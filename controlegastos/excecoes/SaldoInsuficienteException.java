package controlegastos.excecoes;

public final class SaldoInsuficienteException extends RuntimeException {

    public SaldoInsuficienteException() {
        super("A despesa é maior que o saldo disponível e/ou a remoção deixa o saldo negativo.");
    }
}
