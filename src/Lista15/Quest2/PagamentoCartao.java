package Lista15.Quest2;

import java.time.LocalDate;

public class PagamentoCartao extends Pagamento{
    private int parcelas;

    public PagamentoCartao(int codigo, double valCompra, LocalDate data, int parcelas) throws ValorInvalidoException{
        super(codigo, valCompra, data);
        this.parcelas = parcelas;
    }

    @Override
    public double calcularValorFinal(){
        if(parcelas == 1){
            return getValCompra();
        }else if(parcelas <= 6){
            return getValCompra() * 1.05;
        }else{
            return getValCompra() * 1.1;
        }
    }

    public int getParcelas() {
        return parcelas;
    }

    public void setParcelas(int parcelas) {
        this.parcelas = parcelas;
    }
}
