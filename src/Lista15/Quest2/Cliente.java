package Lista15.Quest2;

import java.util.ArrayList;
import java.util.List;

public class Cliente {
    private String CPF;
    private String nome;
    private List<Pagamento> pagamentos = new ArrayList<>();

    public Cliente(String CPF, String nome){
        this.CPF = CPF;
        this.nome = nome;
    }

    public void adicionarPagamento(Pagamento p){
        pagamentos.add(p);
    }

    public double totalCompras(){
        double total = 0;
        for(Pagamento P : pagamentos){
            total += P.calcularValorFinal();
        }
        return total;
    }

    public String getCPF() {
        return CPF;
    }

    public void setCPF(String CPF) {
        this.CPF = CPF;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public List<Pagamento> getPagamentos() {
        return pagamentos;
    }

    public void setPagamentos(List<Pagamento> pagamentos) {
        this.pagamentos = pagamentos;
    }
}
