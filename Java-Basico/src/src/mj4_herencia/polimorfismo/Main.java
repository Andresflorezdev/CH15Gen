package mj4_herencia.polimorfismo;

public class Main {
    public static void main(String[] args) {

        MetodoPago pago = new PagoNequi();
        pago.procesar();

        MetodoPago pago1 = new PagoPSE();
        pago1.procesar();
    }
}
