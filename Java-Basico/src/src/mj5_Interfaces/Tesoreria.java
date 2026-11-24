package mj5_Interfaces;

public class Tesoreria {

    public long pagar(Pagable[] pagos) {
        long total = 0;
        for (int i = 0; i < pagos.length; i++) {
            System.out.println("Pago a " + pagos[i].getBeneficiario() + ": $" + pagos[i].calcularPago());
            total = total + pagos[i].calcularPago();
        }
        return total;
    }
}
