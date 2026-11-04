package cj6_Variables_tipos_datos;

public class GuiaEnvio {
    public static void main(String[] args) {
        int cajas = 3;
        System.out.println("Cajas: " + cajas);

        double pesoKg = 2.75;
        System.out.println("Peso: " + pesoKg + " kg");

        long numeroGuia = 3_104_587_221L;
        System.out.println("Guía: " + numeroGuia);

        char zona = 'B';
        boolean esFragil = true;

        System.out.println("Zona: " + zona);
        System.out.println("Frágil: " + esFragil);

        int valorDeclarado = 350_000;
        System.out.println("Valor declarado: " + valorDeclarado);

        String destinatario = "Valentina Ríos";
        String ciudadDestino = "Tunja";
        System.out.println("Destinatario: " + destinatario.toUpperCase());
        System.out.println("Destino: " + ciudadDestino);

        System.out.println(destinatario.length());
        System.out.println(destinatario.toUpperCase());
        System.out.println(destinatario.charAt(0));
        System.out.println(destinatario);


        System.out.println("============ ENVÍOS ANDINOS ============");
        System.out.printf("Guía N.º:      %d%n", numeroGuia);
        System.out.printf("Destino:       %s (zona %c)%n", ciudadDestino, zona);
        System.out.printf("Destinatario:  %s%n", destinatario.toUpperCase());
        System.out.printf("Contenido:     %d cajas, %.2f kg%n", cajas, pesoKg);
        System.out.printf("Frágil:        %b%n", esFragil);
        System.out.printf("Valor decl.:   $%,d%n", valorDeclarado);
        System.out.println("========================================");

        final int TARIFA_POR_KILO = 4200;
        final double PORCENTAJE_SEGURO = 0.01;
        double costoEnvio = pesoKg * TARIFA_POR_KILO + valorDeclarado * PORCENTAJE_SEGURO;

        System.out.printf("TOTAL A PAGAR: $%,.2f%n", costoEnvio);

    }
}
