package mj5_Interfaces;

public class Factura implements Pagable {

    private String proveedor;
    private String nit;
    private String numero;
    private long valor;

    public Factura(String proveedor, String nit, String numero, long valor) {
        if (proveedor == null || proveedor.isBlank() || nit == null || nit.isBlank()
                || numero == null || numero.isBlank()) {
            throw new IllegalArgumentException("La factura necesita proveedor, NIT y número.");
        }
        if (valor <= 0) {
            throw new IllegalArgumentException("El valor de la factura debe ser mayor que 0. Llegó: " + valor);
        }
        this.proveedor = proveedor;
        this.nit = nit;
        this.numero = numero;
        this.valor = valor;
    }

    @Override
    public String getBeneficiario() {
        return proveedor + " (NIT " + nit + ")";
    }

    @Override
    public long calcularPago() {
        return valor;
    }
}