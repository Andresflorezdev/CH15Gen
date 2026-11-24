package mj4_herencia;

public class Gimnasio {

    public static void main(String[] args) {
        Membresia laura = new Membresia("Laura Pérez");
        System.out.println(laura.getSocio() + " paga $" + laura.calcularPrecio());

        MembresiaEstudiante andres = new MembresiaEstudiante("Andrés Pinzón", "Universidad Nacional");
        System.out.println(andres.getSocio() + " estudia en " + andres.getUniversidad() + " y paga $" + andres.calcularPrecio());
    }
}

