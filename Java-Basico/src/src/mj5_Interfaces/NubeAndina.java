package mj5_Interfaces;

public class NubeAndina {
    public static void main(String[] args) {
        EmpleadoPlanta valentina = new EmpleadoPlanta("Valentina Ríos", "1020304050", 4_500_000);
        AprendizSena kevin = new AprendizSena("Kevin Morales", "1001234567");

        Empleado[] nomina = { valentina, kevin };
        for (int i = 0; i < nomina.length; i++) {
            System.out.println(nomina[i].desprendible());
        }

        Pagable[] pagosDelMes = {
                valentina,
                kevin,
                new Contratista("Julián Torres", "79888777", 80, 55_000),
                new Factura("Conexión Andina SAS", "900123456-7", "FE-1043", 1_190_000)
        };

        Tesoreria tesoreria = new Tesoreria();
        long total = tesoreria.pagar(pagosDelMes);
        System.out.println("Total girado: $" + total);
    }
}
