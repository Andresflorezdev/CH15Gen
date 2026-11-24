package Mj2Poo;

public class DespachoDelDia {
    public static void main(String[] args) {
        // objeto 1
        Envio envio1 = new Envio("Carolina Ruiz", 12.6, 'B', true);

        System.out.printf("Guia · %s · %.1f kg · zona %c · Fragil: %s%n",
                envio1.getCliente(), envio1.getPesoKg(), envio1.getZona(), envio1.isFragil() ? "si" : "No");

        // objeto 2
        Envio envio2 = new Envio( "Rafael",  15,  'B', true );
        System.out.printf("Guia · %s · %.1f kg · zona %c · Fragil: %s%n",
                envio2.getCliente(), envio2.getPesoKg(), envio2.getZona(), envio2.isFragil() ? "si" : "No");

        /*
        Envio envio3 = new Envio();
        envio3.cliente = "Andrés Pinzón";
        envio3.pesoKg = -12;
        envio3.zona = 'C';
        envio3.fragil = false;
        System.out.printf("Guía · %s · %.1f kg · zona %c · Frágil: %s%n",
                envio3.cliente, envio3.pesoKg, envio3.zona,
                envio3.fragil ? "Sí" : "No");

        // este es otro ejemplo
        Producto producto = new Producto();
        producto.nombre = "papitas";
        producto.stock = 5;
        producto.descripcion = "son papas con limon";

        Envio vacio = new Envio();
        System.out.println(vacio.cliente);
        System.out.println(vacio.pesoKg);
        System.out.println(vacio.fragil);
        System.out.println(vacio);
        */
    }
}
