package colecciones;

import java.util.HashMap;
import java.util.Map;

public class Duraciones {
    public static void main(String[] args) {
        Map<String, Integer> minutos = new HashMap<>();
        minutos.put("lectura", 5);
        minutos.put("pausa", 2);
        minutos.put("lectura", 8);
        System.out.println("Escritura: " + minutos.getOrDefault("escritura", 0));
        System.out.println("Claves guardadas: " + minutos.size());
        System.out.println("Lectura: " + minutos.get("lectura"));
    }
}
