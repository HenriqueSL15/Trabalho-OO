package controlegastos.excecoes;

public final class DescricaoInvalidaOuNulaException extends RuntimeException {

    public DescricaoInvalidaOuNulaException (String mensagem) {
        super(mensagem);
    }
}
