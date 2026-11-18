package Aula12.Lista14.ExemploComposicao;

public class ValorInvalidoException extends IllegalArgumentException {

    public ValorInvalidoException() {
    }

    public ValorInvalidoException(String message) {
        super(message);
    }
}