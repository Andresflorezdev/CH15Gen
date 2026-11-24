package Mj1_metodos;

public class CuentasMesa {
    private int mesa;
    private String mesero;
    private long subtotal;

    public CuentasMesa() {
    }

    public String getMesero() {
        return mesero;
    }

    public long getSubtotal() {
        return subtotal;
    }

    public int getMesa() {
        return mesa;
    }

    public void setMesero(String mesero) {
        if (mesero == null || mesero.isBlank()) {
            System.out.println("El mesero no puede quedar vacío.");
            return;
        }
        this.mesero = mesero;
    }
}
