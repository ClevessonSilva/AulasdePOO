package Aula12.Lista14.ExemploComposicao;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        List<Conta> lista = new ArrayList<>();

        int opc = 0;

        do {
            System.out.print("opc: ");
            opc = scanner.nextInt();
            if (opc == 1) {
                System.out.print("Digite o nome: ");
                String nomeCliente = scanner.next();

                System.out.print("Digite o cpf: ");
                String cpfCliente = scanner.next();

                System.out.print("Digite o end: ");
                String endCliente = scanner.next();

                Cliente cliente = new Cliente(cpfCliente, nomeCliente, endCliente);

                System.out.print("Digite o numero: ");
                String numero = scanner.next();

                ContaCorrente conta = new ContaCorrente(numero, cliente);
                lista.add(conta);
            }

            if (opc == 2) {
                System.out.print("Digite o numero da conta: ");
                String numero = scanner.next();
                for (Conta c : lista) {
                    if (numero.equals(c.getNumero())) {
                        try {

                            System.out.print("Digite o valor desejado: ");
                            double valor = scanner.nextDouble();
                            c.debitar(valor);
                            System.out.println("Saque efetuado com sucesso!");

                        } catch (ValorInvalidoException e) {
                            System.out.println("Valor invalido");
                        } catch (SaldoInsufException e) {
                            System.out.println("Sai daqui pobre!");
                        } catch (Exception e) {
                            System.out.println("Ocorreu um erro inesperado!");
                        }
                    }
                }
            }

            if (opc == 3) {
                System.out.print("Digite o numero da conta: ");
                String numero = scanner.next();

                for (Conta c : lista) {
                    if (numero.equals(c.getNumero())) {
                        System.out.println("Numero: " + c.getNumero());
                        System.out.println("CPF Cliente: " + c.getCliente().getCpf());
                        System.out.println("Nome Cliente: " + c.getCliente().getNome());

                        System.out.println("Saldo: " + c.getSaldo());
                    }
                }
            }

            // Alterar o nome do Cliente de uma Conta
            if (opc == 4) {
                System.out.print("Digite o numero da conta: ");
                String numero = scanner.next();

                for (Conta c : lista) {
                    if (numero.equals(c.getNumero())) {
                        System.out.print("Digite o novo nome do cliente: ");
                        String nomeCliente = scanner.next();

                        // Alterar apenas o nome do Cliente atual
                        c.getCliente().setNome(nomeCliente);

                        // Alterar o Cliente, enviando um novo cliente
                        // c.setCliente(new Cliente("cpf", "nome", "endereco"));
                    }
                }
            }

        } while (opc != 0);

    }

}
