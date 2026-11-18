package Aula12.Lista14.ExemploComposicao;

public class ContaPoupanca extends Conta {

    private double taxa;

    public ContaPoupanca(String numero, Cliente cliente, double taxa) {
        super(numero, cliente);
        this.taxa = taxa;
    }

    public void atualizar() {
        double valor = super.getSaldo() * (this.taxa / 100);
        super.creditar(valor);
    }

    public double getTaxa() {
        return taxa;
    }

    public void setTaxa(double taxa) {
        this.taxa = taxa;
    }
}