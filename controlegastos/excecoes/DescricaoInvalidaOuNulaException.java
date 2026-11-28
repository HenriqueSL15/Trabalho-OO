package controlegastos.excecoes;

public class DescricaoInvalidaOuNulaException extends RuntimeException {

    public DescricaoInvalidaOuNulaException (String mensagem) {
        super(mensagem);
    }
}
