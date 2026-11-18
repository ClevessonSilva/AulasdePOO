package Aula12.Lista14.ExemploComposicao;

public class SaldoInsufException extends IllegalArgumentException {

    public SaldoInsufException() {
    }

    public SaldoInsufException(String message) {
        super(message);
    }
}
