package Aula10.Lista12;

public class ContaCorrente extends Conta implements Tributavel, PossuiLimite, CobraTarifa{

    public ContaCorrente(int numero, String agencia, String nomeCliente, double saldo){
        super(numero, agencia, nomeCliente, saldo);
    }
    @Override
    public void debitar(double valor) {
        this.getSaldo() +
    }

    @Override
    void atualizar() {

    }

    @Override
    public double calcularTarifa(double valor) {
        return 0;
    }

    @Override
    public double getLimite() {
        return this.getSaldo()*0.2;
    }

    @Override
    public double saldoDisponivel() {
        return this.saldo;
    }

    @Override
    public double calcularImposto() {
        return 0;
    }
}
