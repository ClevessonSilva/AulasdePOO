package Lista15.Quest2;

import java.time.LocalDate;

public class PagamentoPix extends Pagamento{

    public PagamentoPix(int codigo, double valCompra, LocalDate data) throws ValorInvalidoException{
        super(codigo, valCompra, data);
    }

    @Override
    public double calcularValorFinal(){
        if(getValCompra() <= 500){
            return getValCompra() * 0.97;
        }else{
            return getValCompra() * 0.95;
        }
    }
}
