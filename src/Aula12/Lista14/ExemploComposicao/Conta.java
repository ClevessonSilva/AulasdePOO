package Aula12.Lista14.ExemploComposicao;

public class Conta {

    private String numero;
    private double saldo;
    private Cliente cliente;


    public Conta(String numero, Cliente cliente) {
        this.numero = numero;
        this.cliente = cliente;
        this.saldo = 100;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public Cliente getCliente() {
        return this.cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }


//    public String getNomeCliente() {
//        return nomeCliente;
//    }
//
//    public void setNomeCliente(String nomeCliente) {
//        this.nomeCliente = nomeCliente;
//    }

    public double getSaldo() {
        return saldo;
    }

    public void debitar(double valor) throws Exception {
        if (valor < 0) {
            throw new ValorInvalidoException("Valor invalido");
        }

        if (valor > this.getSaldo()) {
            throw new SaldoInsufException("Voce é liso!");
        }

        // if (valor > 0 && valor <= this.saldo) {
        this.saldo -= valor;
        //}
    }

    public void creditar(double valor) {
        if (valor > 0) {
            this.saldo += valor;
        }
    }


}
