package controlegastos.excecoes;

public final class CategoriaNaoDefinidaException extends RuntimeException {

    public CategoriaNaoDefinidaException(String mensagem) {
        super(mensagem);
    }
}
