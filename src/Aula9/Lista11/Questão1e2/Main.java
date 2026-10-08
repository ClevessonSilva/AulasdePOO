package Aula9.Lista11.Questão1e2;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        List<ObjGeometrico> objetos = new ArrayList<>();

        int opc = 0;

        do{
            System.out.println("1 - Digitar valor de b e h");
            System.out.println("2 - Calc Area");
            System.out.println("3 - Calc Perimetro");
            System.out.println("0 - Sair");
            opc = sc.nextInt();

            if(opc == 1){
                System.out.println("Digite o valor da base: ");
                double base = sc.nextDouble();
                System.out.println("Digite o valor da altura: ");
                double altura = sc.nextDouble();

                Retangulo Ret = new Retangulo(base, altura);
                objetos.add(Ret);
            }

            if(opc == 2){
                for(int i = 0; i < objetos.size(); i++){
                    ObjGeometrico obj = objetos.get(i);
                    System.out.println(objetos.get(i).calcArea());
                }

            }

            if(opc == 3){
                for(int i = 0; i < objetos.size(); i++){
                    ObjGeometrico obj = objetos.get(i);
                    System.out.println(objetos.get(i).calcPerimetro());
                }
            }

        }while (opc != 0);

    }
}
