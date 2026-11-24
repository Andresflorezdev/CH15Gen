package mj5_Interfaces.ejemploCarro;

public abstract class Vehiculo {
    protected String marca;

    // metodo concreto - todas las hijas lo heredan
    public void encender() {
        System.out.println("prendiendo");
    }

    // metodo - cada hija lo implementa
    // no tiene implementacion
    public abstract double calcularCostoKm();
}
