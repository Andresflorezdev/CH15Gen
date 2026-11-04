package cj8_Control_Flow;

import java.util.Scanner;

public class LiquidadorEnvio {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Cantidad de cajas");
        int cantidadCajas = sc.nextInt();
        System.out.println("Cajas en el envio: " + cantidadCajas);

        double[] pesosCajas = new double[cantidadCajas];
        double pesoTotal = 0;
        for (int i = 0; i < pesosCajas.length; i++) {
            System.out.printf("Peso caja %d (kg): ", i + 1);
            pesosCajas[i] = sc.nextDouble();
            pesoTotal += pesosCajas[i];
        }
        System.out.printf("Peso total: %.1f kg%n", pesoTotal);

        final int RECARGO_CARGA_PESADA = 18000;
        String tipoCarga;
        int recargaPeso;
         if (pesoTotal > 50) {
            System.out.println("Envio no recibido: pasa de 50 kg. Se programa camion.");
            return;
        } else if (pesoTotal > 30) {
            tipoCarga = "PESADA";
            recargaPeso = RECARGO_CARGA_PESADA;
        } else {
            tipoCarga = "NORMAL";
            recargaPeso = 0;
        }
        System.out.printf("Carga: %s, recargo $%,d%n", tipoCarga, recargaPeso);
        System.out.print("¿Es fragil? (true/false): ");
        boolean esFragil = sc.nextBoolean();
        sc.nextLine();

        String textoFragil = esFragil ? "Si": "No";
        System.out.println("Fragil: " + textoFragil);

        final int RECARGO_EXPRESS = 9000;
        System.out.print("Servicio (normal/express): ");

        String campoServicio = sc.nextLine();

        String servicio = campoServicio.toUpperCase();
        int recargoServicio = 0;
        if (servicio.equals(("EXPRESS"))) {
            recargoServicio = RECARGO_EXPRESS;
        }
        System.out.printf("Servicio: %s, recargo $%,d%n",
                servicio, recargoServicio);

        char zona;
        int tarifaPorKilo;
        do {
            System.out.print("Zona (A, B o C): ");
            zona = sc.next().charAt(0);
            tarifaPorKilo = switch (zona) {
                case 'A', 'a' -> 3200;
                case 'B', 'b' -> 4200;
                case  'C', 'c' -> 5900;
                default -> 0;
            };
            if (tarifaPorKilo == 0) {
                System.out.println("Zona no valida: " + zona + ". Intenta de nuevo.");
            }
        } while (tarifaPorKilo == 0);

        System.out.printf("Tarifa zona %c: $%,d por kg%n", zona, tarifaPorKilo);

        long total = Math.round(pesoTotal * tarifaPorKilo) + recargaPeso + recargoServicio;
        System.out.printf("Total a pagar: $%,d%n", total);



        sc.close();
    }
}
