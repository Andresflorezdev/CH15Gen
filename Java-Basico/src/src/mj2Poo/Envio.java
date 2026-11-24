package Mj2Poo;

public class Envio {

    private String cliente;
    private double pesoKg;
    private char zona;
    private boolean fragil;

    public Envio(String cliente, double pesoKg, char zona, boolean fragil) {
        this.cliente = cliente;
        this.pesoKg = pesoKg;
        this.zona = zona;
        this.fragil = fragil;
    }

    public String getCliente() {
        return cliente;
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public char getZona() {
        return zona;
    }

    public boolean isFragil() {
        return fragil;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }
}
