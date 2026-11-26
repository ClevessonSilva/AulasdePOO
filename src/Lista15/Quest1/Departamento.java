package Lista15.Quest1;

import java.util.ArrayList;
import java.util.List;

public class Departamento {
    private int codigo;
    private String nome;
    private String sigla;
    private List<Funcionario> funcionarios = new ArrayList<>();


    public Departamento(int codigo, String nome, String sigla){
        this.codigo = codigo;
        this.nome = nome;
        this.sigla = sigla;
    }

    public void adicionarFuncionario(Funcionario f){
        funcionarios.add(f);
    }

    public double totalFolha(){
        double total = 0;
        for(Funcionario f : funcionarios){
            total += f.calcularSalario();
        }
        return total;
    }

    public List<Funcionario> getFuncionarios(){
        return funcionarios;
    }

    public String getSigla() {
        return sigla;
    }


    public void setSigla(String sigla) {
        this.sigla = sigla;
    }


    public int getCodigo() {
        return codigo;
    }


    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }


    public String getNome() {
        return nome;
    }


    public void setNome(String nome) {
        this.nome = nome;
    }
}

