package mj5_Interfaces;

public class AprendizSena extends Empleado {

    public static final long PORCENTAJE_ETAPA_LECTIVA = 75;

    public AprendizSena(String nombre, String cedula) {
        super(nombre, cedula);
    }

    @Override
    public long calcularPago() {
        return SALARIO_MINIMO * PORCENTAJE_ETAPA_LECTIVA / 100;
    }

    @Override
    public String tipoVinculacion() {
        return "Aprendiz SENA (etapa lectiva)";
    }
}
