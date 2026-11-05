package controlegastos.excecoes;

public final class ValorInvalidoException extends RuntimeException {

    public ValorInvalidoException() {
        super("O valor da transação é negativo.");
    }
}
