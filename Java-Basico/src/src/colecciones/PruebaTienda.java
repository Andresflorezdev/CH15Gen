package colecciones;

public class PruebaTienda {
    public static void main(String[] args) {
        Pedido laura = new Pedido("Laura");
        laura.agregar("Leche");
        laura.agregar("Leche");
        laura.agregar("Pan tajado");
        laura.agregar("Huevos x6");
        System.out.println("Productos: " + laura.cantidad());
        System.out.println("Primero: " + laura.productoEn(0));
        System.out.println("¿Lleva huevos? " + laura.contiene("Huevos x6"));

        laura.cambiar(2, "Arroz 1 kg");
        laura.quitar("Leche");
        laura.imprimir();

        Tienda donJorge = new Tienda();
        System.out.println(donJorge.registrarCliente(laura.getCliente()));
        System.out.println(donJorge.registrarCliente("Andrés"));
        System.out.println(donJorge.registrarCliente("Laura"));
        System.out.println("Clientes distintos hoy: " + donJorge.cantidadClientes() + " " + donJorge.getClientesDelDia());

        donJorge.recibir("Leche", 10);
        donJorge.recibir("Leche", 8);
        donJorge.recibir("Huevos x6", 5);
        donJorge.recibir("Arroz 1 kg", 20);
        System.out.println("Leche: " + donJorge.unidadesDe("Leche") + " · Pan tajado: " + donJorge.unidadesDe("Pan tajado"));

        Pedido camila = new Pedido("Camila");
        camila.agregar("Leche");
        camila.agregar("Leche");
        camila.agregar("Arroz 1 kg");
        System.out.println("Total de Camila: $" + donJorge.despachar(camila));
        System.out.println("Total de Laura: $" + donJorge.despachar(laura));

        Pedido andres = new Pedido("Andrés");
        andres.agregar("Leche");
        for (int i = 0; i < 6; i++) {
            andres.agregar("Huevos x6");
        }
        try {
            donJorge.despachar(andres);
        } catch (IllegalArgumentException e) {
            System.out.println("Pedido de Andrés rechazado: " + e.getMessage());
        }
        donJorge.imprimirInventario();
        System.out.println("Clientes de hoy: " + donJorge.getClientesDelDia());

        donJorge.recibir("Sal", 2);
        Pedido nora = new Pedido("Nora");
        nora.agregar("Leche");
        nora.agregar("Sal");
        try {
            donJorge.despachar(nora);
        } catch (IllegalArgumentException e) {
            System.out.println("Pedido de Nora rechazado: " + e.getMessage());
        }
        System.out.println("Tras el rechazo · Leche: " + donJorge.unidadesDe("Leche") + " · Sal: " + donJorge.unidadesDe("Sal"));
    }
}