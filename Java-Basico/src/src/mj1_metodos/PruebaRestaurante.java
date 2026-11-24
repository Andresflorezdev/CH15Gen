package mj1_metodos;

public class PruebaRestaurante {
    public static void main(String[] args) {
        CuentaMesa mesa4 = new CuentaMesa(4, "Kevin");
        mesa4.agregarConsumo("Ajiaco", 32000);
        mesa4.agregarConsumo("Bandeja paisa", 38000);
        mesa4.agregarConsumo("Limonada de coco", 15000);
        mesa4.imprimirCuenta();

        long total = mesa4.calcularTotal();
        System.out.println("Total guardado para el datáfono: $" + total);

        CuentaMesa mesa7 = new CuentaMesa(7, "Yuli");
        mesa7.imprimirCuenta();

        System.out.println("Propina del 5%: $" + mesa4.calcularPropina(0.05));
        System.out.println("Mesas abiertas hoy: " + CuentaMesa.getCuentasAbiertas());
    }
}