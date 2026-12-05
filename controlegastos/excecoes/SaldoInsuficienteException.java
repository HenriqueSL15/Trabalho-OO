package controlegastos.excecoes;

public final class SaldoInsuficienteException extends ControleGastosException {

    public SaldoInsuficienteException(String mensagem) {
        super(mensagem);
    }
}
