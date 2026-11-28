package Lista15.Quest2;

import java.time.LocalDate;

public class PagamentoBoleto extends Pagamento{
    private int diasVencimento;

    public PagamentoBoleto(int codigo, double valCompra, LocalDate dataPagamento, int diasVencimento) throws ValorInvalidoException{
        super(codigo, valCompra, dataPagamento);
        this.diasVencimento = diasVencimento;
    }

    @Override
    public double calcularValorFinal(){
        if(diasVencimento <= 5){
            return getValCompra() * 0.98;
        }else if(diasVencimento <= 10){
            return getValCompra();
        }else{
            return getValCompra() * 1.02;
        }
    }

    public int getDiasVencimento(){
        return diasVencimento;
    }
}
