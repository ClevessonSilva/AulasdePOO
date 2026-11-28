package Lista15.Quest2;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class main {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        List<Cliente> Clientes = new ArrayList<>();
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        int opc = 0;

        do{
            System.out.println("1 - Registrar um novo pagamento (Cartão de Crédito, PIX ou Boleto) - Buscar pelo CPF");
            System.out.println("2 - Listar todos os pagamentos de um cliente (Buscar pelo nome do Cliente)");
            System.out.println("3 - Exibir o cliente com maior volume de compras (valor final)");
            System.out.println("0 - Sair");
            opc = sc.nextInt();

            if(opc == 1){
                System.out.println("Insira o CPF do clinete: ");
                String cpfDigitado = sc.next();

                try{
                    String cpfNum = cpfDigitado.replaceAll("\\D","");
                    if(!cpfNum.matches("\\d{11}")){
                        throw new CPFInvalidoException("O CPF precisa ter 11 digitos");

                    }

                    String CPF = cpfNum.substring(0,3) + "." + cpfNum.substring(3,6) + "." + cpfNum.substring(6,9) + "-" + cpfNum.substring(9, 11);
                    System.out.println("CPF informado: " +CPF);

                    Cliente cli = null;
                    for(Cliente C : Clientes){
                        if(C.getCPF().equals(CPF)){
                            cli = C;
                        }
                    }

                    System.out.println("Cleinte novo? (1 - Sim | 2 - Não): ");
                    int cliNovo = sc.nextInt();

                    if(cliNovo == 1){
                        if(cli != null){
                            throw new ClienteDuplicadoException("Já existe um cliente com esse CPF");
                        }
                        System.out.println("Insira o nome do cliente: ");
                        String nomeCli = sc.next();

                        cli = new Cliente(CPF, nomeCli);
                        Clientes.add(cli);
                        System.out.println("Cliente cadastrado");
                    }

                    if(cli == null){
                        System.out.println("Cliente não encontrado");
                    }else{
                        System.out.println("Insira o código da transação: ");
                        int codigo = sc.nextInt();
                        System.out.println("Insira o Valor da compra: ");
                        double valor = sc.nextDouble();
                        System.out.println("Qual a forma de pagamento (1- Cartão, 2 - Pix, 3 - Boleto): ");
                        int tipoPgto = sc.nextInt();

                        LocalDate hoje = LocalDate.now();
                        Pagamento P = null;

                        if(tipoPgto == 1 ){
                            System.out.println("Parcelado em quantas vezes?");
                            int parcelas = sc.nextInt();

                            if(parcelas < 1 || parcelas > 12){
                                System.out.println("Quantidade invalida");
                            }else{
                                P = new PagamentoCartao(codigo, valor, hoje, parcelas);
                            }
                        }else if(tipoPgto == 2){
                            P = new PagamentoPix(codigo, valor, hoje);

                        }else if(tipoPgto == 3){
                            System.out.println("Insira a quantidade de dias para o vencimento: ");
                            int dias = sc.nextInt();

                            if(dias < 0 ){
                                System.out.println("Quantidade invalida");
                            }else{
                                P = new PagamentoBoleto(codigo, valor, hoje, dias);
                            }
                        }else{
                            System.out.printf("Forma de pagamento invalida");
                        }

                        if(P != null){
                            cli.adicionarPagamento(P);
                            System.out.println("Valor final: R$" + P.calcularValorFinal());
                        }
                    }
                }catch(CPFInvalidoException | ClienteDuplicadoException | ValorInvalidoException e){
                    System.out.println("Erro: " + e.getMessage());
                }
            }

            if(opc == 2){
                System.out.println("Insira o nome do Cliente: ");
                String nomeBusca = sc.next();

                boolean achou = false;
                for(Cliente C : Clientes){
                    if(C.getNome().equalsIgnoreCase(nomeBusca)){
                        achou = true;
                        System.out.println("Cliente: " + C.getNome() + " (CPF " + C.getCPF() + ")");

                        if(C.getPagamentos().isEmpty()){
                            System.out.println("Nenhum pagamento registrado");
                        }

                        for(Pagamento P : C.getPagamentos()){
                            System.out.printf("Transação: %d | Tipo: %s | Data: %s | Valor da compra: R$%.2f | Valor final: R$%.2f%n", P.getCodigo(), P.getClass().getSimpleName(), P.getDataPagamento().format(fmt), P.getValCompra(), P.calcularValorFinal());
                        }
                    }
                }
                if(!achou){
                    System.out.println("Cliente não encontrado");
                }
            }

            if(opc == 3){
                Cliente maior = null;
                for(Cliente C : Clientes){
                    if(maior == null || C.totalCompras() > maior.totalCompras()){
                        maior = C;
                    }
                }
                if(maior == null){
                    System.out.println("Nenhum cliente cadastrado");
                }else{
                    System.out.printf("Maior volume de compras: %s (CPF %s) - R$ %.2f%n", maior.getNome(), maior.getCPF(), maior.totalCompras());
                }
            }
        }while(opc != 0);
    }
}