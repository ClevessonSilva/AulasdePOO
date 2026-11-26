package Lista15.Quest1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;


public class main {
    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
        List<Departamento> Dep = new ArrayList<>();
        int opc = 0;


        do{
            System.out.println("1 - Cadastro de novo Departamento");
            System.out.println("2 - Cadastrar novo funcionário (Buscar pela sigla do Departamento)");
            System.out.println("3 - Aplicar aumento aos funcionários de um Departamento (Buscar pela sigla do Departamento)");
            System.out.println("4 - Listar funcionários de um Departamento (Buscar pela sigla do Departamento)");
            System.out.println("5 - Listar todos os departamentos, o número de funcionários e o valor total da folha de pagamento;");
            System.out.println("6 - Exibir a folha de pagamento (Nome, salário de cada funcionário e o total geral)");
            System.out.println("0 - Sair");
            opc = sc.nextInt();


            if(opc == 1){
                System.out.println("Insira o código do Departamento: ");
                int idDep = sc.nextInt();
                System.out.println("Insira o nome do Departamento: ");
                String nomeDep = sc.next();
                System.out.println("Insira a sigla do Departamento: ");
                String siglaDep = sc.next();


                Departamento D = new Departamento(idDep, nomeDep, siglaDep);
                Dep.add(D);
            }

            if(opc == 2){
                System.out.println("Insira a sigla do Departamento: ");
                String siglaBusca = sc.next();

                Departamento encontrado = null;
                for(Departamento D : Dep){
                    if(D.getSigla().equalsIgnoreCase(siglaBusca)){
                        encontrado = D;
                    }
                }

                try{
                    if(encontrado == null){
                        throw new DepartamentoNaoEncontradoException("Departamento de sigla "+siglaBusca+"não encontrado.");
                    }

                    System.out.println("Insira o id do Funcionário: ");
                    int idFunc = sc.nextInt();
                    System.out.println("Insira o nome do Funcionário: ");
                    String nomeFunc = sc.next();
                    System.out.println("Insira o salário base do Funcionário: ");
                    double salario = sc.nextDouble();
                    System.out.println("Tipo (1 - Gerente, 2 - Assistente Administrativo, 3 - Estagiário): ");
                    int tipo = sc.nextInt();

                    Funcionario F = null;
                    if(tipo == 1){
                        F = new Gerente(idFunc, nomeFunc, salario);
                    }else if(tipo == 2){
                        F = new AsAdm(idFunc, nomeFunc, salario);
                    }else if(tipo == 3){
                        F = new Estagiario(idFunc, nomeFunc, salario);
                    }else{
                        System.out.printf("Tipo inválido");
                    }

                    if(F != null){
                        encontrado.adicionarFuncionario(F);
                        System.out.println("Funcionário cadastrado");
                    }
                }catch (DepartamentoNaoEncontradoException | ValorInvalidoException e) {
                    System.out.println("Erro: " + e.getMessage());
                }
            }

            if(opc == 3){
                System.out.println("Insira a sigla do Departamento: ");
                String siglaBusca = sc.next();

                Departamento encontrado = null;
                for(Departamento D : Dep){
                    if(D.getSigla().equalsIgnoreCase(siglaBusca)){
                        encontrado = D;
                    }
                }

                try{
                    if(encontrado == null || encontrado.getFuncionarios().isEmpty()){
                        throw new DepartamentoNaoEncontradoException("Nenhum funcionário pertence a este departamento.");
                    }
                    for(Funcionario F : encontrado.getFuncionarios()){
                        F.aplicarAumento();
                    }
                    System.out.println("Aumento aplicado a " + encontrado.getFuncionarios().size() + "funcionário(s).");
                }catch(DepartamentoNaoEncontradoException e){
                    System.out.println("Erro: "+ e.getMessage());
                }
            }

            if(opc == 4){
                System.out.println("Insira a sigla do Departamento: ");
                String siglaBusca = sc.next();

                Departamento encontrado = null;
                for(Departamento D : Dep){
                    if(D.getSigla().equalsIgnoreCase(siglaBusca)){
                        encontrado = D;
                    }
                }

                try{
                    if(encontrado == null || encontrado.getFuncionarios().isEmpty()){
                        throw new DepartamentoNaoEncontradoException("Nenhum Funcionário pertence a essa sigla");
                    }

                    for(Funcionario F : encontrado.getFuncionarios()){
                        System.out.printf("Matrícula: %d | Nome: %s | Cargo: %s | Salário: R$ %.2f%n", F.getId(), F.getNome(), F.getClass().getSimpleName(), F.calcularSalario());
                    }
                }catch(DepartamentoNaoEncontradoException e){
                    System.out.println("Erro: "+ e.getMessage());
                }
            }

            if(opc == 5){
                if(Dep.isEmpty()){
                    System.out.println("Nenhum Departamento cadastrado.");
                }

                for(Departamento D : Dep){
                    System.out.printf("%s (%s) | Funcionários: %d | Total da folha: R$ %.2f%n", D.getNome(), D.getSigla(), D.getFuncionarios().size(), D.totalFolha());
                }
            }

            if(opc == 6){
                double totalGeral = 0;
                for(Departamento D : Dep){
                    for(Funcionario F : D.getFuncionarios()){
                        System.out.printf("%s - R$ %.2f%n", F.getNome(), F.calcularSalario());
                        totalGeral += F.calcularSalario();
                    }
                }
                System.out.printf("Total Geral: R$ %.2f%n", totalGeral);
            }

        }while(opc != 0);
    }
}
