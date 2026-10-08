package Aula9.Lista11.Questão3;

public class Circulo implements ObjGeometrico{

    private double raio;

    public Circulo(double raio){
        this.raio = raio;
    }

    public double getRaio(){
        return raio;
    }

    public void setRaio(double raio){
        this.raio = raio;
    }

    @Override
    public double calcArea(){
        return Math.PI * (this.raio * this.raio);
    }

    public double calcPerimetro(){
        return 2 * Math.PI * this.raio;
    }
}
