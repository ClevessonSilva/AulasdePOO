package Lista15.Quest1;

public class AsAdm extends Funcionario {


    public AsAdm(int id, String nome, double salarioBase) throws ValorInvalidoException {
        super(id, nome, salarioBase);
    }


    @Override
    public double calcularSalario() {
        return (super.getSalarioBase()+(super.getSalarioBase()*0.05));
    }


}

