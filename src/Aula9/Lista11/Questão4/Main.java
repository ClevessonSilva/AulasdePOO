package Aula9.Lista11.Questão4;

import Aula9.Lista11.Questão3.Circulo;
import Aula9.Lista11.Questão3.ObjGeometrico;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        List<Aula9.Lista11.Questão3.ObjGeometrico> objetos = new ArrayList<>();

        int opc = 0;

        do{
            System.out.println("1 - Digitar valor de R");
            System.out.println("2 - Calc Area");
            System.out.println("3 - Calc Perimetro");
            System.out.println("0 - Sair");
            opc = sc.nextInt();

            if(opc == 1){
                double raio = sc.nextDouble();

                Circulo cir = new Circulo(raio);
                objetos.add(cir);
            }

            if(opc == 2){
                for(int i = 0; i < objetos.size(); i++){
                    Aula9.Lista11.Questão3.ObjGeometrico obj = objetos.get(i);
                    System.out.println(objetos.get(i).calcArea());
                }
            }

            if(opc == 3){
                for(int i = 0; i < objetos.size(); i++){
                    ObjGeometrico obj = objetos.get(i);
                    System.out.println(objetos.get(i).calcPerimetro());
                }
            }
        }while (opc!=0);
    }
}
