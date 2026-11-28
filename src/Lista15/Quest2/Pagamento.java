package Lista15.Quest2;

import java.time.LocalDate;

public abstract class Pagamento {
    private int codigo;
    private double valCompra;
    private LocalDate dataPagamento;

    public Pagamento(int codigo, double valCompra, LocalDate dataPagamento) throws ValorInvalidoException{
        if(valCompra <= 0){
            throw new ValorInvalidoException("O valor da compra deve ser maior que zero.");
        }
        this.codigo = codigo;
        this.valCompra = valCompra;
        this.dataPagamento = dataPagamento;
    }

    public abstract double calcularValorFinal();

    public int getCodigo(){
        return codigo;
    }

    public double getValCompra(){
        return valCompra;
    }

    public LocalDate getDataPagamento(){
        return dataPagamento;
    }

    public void setCodigo(int codigo){
        this.codigo = codigo;
    }

    public void setValCompra(double valCompra){
        this.valCompra = valCompra;
    }

    public void setDataPagamento(LocalDate dataPagamento){
        this.dataPagamento = dataPagamento;
    }
}
