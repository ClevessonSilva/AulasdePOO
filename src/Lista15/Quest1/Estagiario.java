package Lista15.Quest1;

public class Estagiario extends Funcionario{


    public Estagiario(int id, String nome, double salarioBase) throws ValorInvalidoException{
        super(id, nome, salarioBase);
    }


    public double calcularSalario(){
        return (super.getSalarioBase()*0.60);
    }
}
