package Lista15.Quest1;

public abstract class Funcionario {
    private int id;
    private String nome;
    private double salarioBase;


    public Funcionario(int id, String nome, double salarioBase) throws ValorInvalidoException {
        this.id = id;
        this.nome = nome;
        setSalarioBase(salarioBase);
    }


    public void aplicarAumento(){
        this.salarioBase = this.salarioBase*1.10;

    }


    abstract public double calcularSalario();


    public int getId() {
        return id;
    }


    public void setId(int id) {
        this.id = id;
    }


    public String getNome() {
        return nome;
    }


    public void setNome(String nome) {
        this.nome = nome;
    }


    public double getSalarioBase() {
        return salarioBase;
    }


    public void setSalarioBase(double salarioBase) throws ValorInvalidoException{
        if(salarioBase < 0){
            throw new ValorInvalidoException("O salário não pode ser menor que zero.");
        }
        this.salarioBase = salarioBase;
    }
}
