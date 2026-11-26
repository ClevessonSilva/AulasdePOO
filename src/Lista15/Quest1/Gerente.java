package Lista15.Quest1;

public class Gerente extends Funcionario{


    public Gerente(int id, String nome, double salarioBase) throws ValorInvalidoException{
        super(id, nome, salarioBase);
    }


    @Override
    public double calcularSalario() {
        return (super.getSalarioBase()+(super.getSalarioBase()*0.2));
    }
}

