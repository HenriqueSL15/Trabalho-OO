package controlegastos.excecoes;

public final class CategoriaNaoDefinidaException extends RuntimeException {

    public CategoriaNaoDefinidaException() {
        super("A transação não tem categoria atribuída, ou a categoria atribuída é de tipo incompatível.");
    }
}
