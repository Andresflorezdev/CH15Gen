package colecciones;

import java.util.LinkedHashSet;
import java.util.Set;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.LinkedHashSet;
import java.util.Set;

public class Tienda {

    private static final Map<String, Long> PRECIOS = Map.of(
            "Leche", 4_800L,
            "Pan tajado", 6_500L,
            "Huevos x6", 7_200L,
            "Arroz 1 kg", 4_300L
    );
    private final Set<String> clientesDelDia = new LinkedHashSet<>();

    private final Map<String, Integer> inventario = new HashMap<>();
    public void recibir(String producto, int unidades) {
        if (unidades <= 0) {
            throw new IllegalArgumentException("Las unidades deben ser mayores que 0. Llegó: " + unidades);
        }
        int actuales = unidadesDe(producto);
        inventario.put(producto, actuales + unidades);
    }

    public int unidadesDe(String producto) {
        return inventario.getOrDefault(producto, 0);
    }
    public boolean registrarCliente(String cliente) {
        return clientesDelDia.add(cliente);
    }

    public int cantidadClientes() {
        return clientesDelDia.size();
    }

    public Set<String> getClientesDelDia() {
        return new LinkedHashSet<>(clientesDelDia);
    }

    private Map<String, Integer> contarProductos(Pedido pedido) {
        Map<String, Integer> pedidas = new HashMap<>();
        for (String producto : pedido.getProductos()) {
            pedidas.put(producto, pedidas.getOrDefault(producto, 0) + 1);
        }
        return pedidas;
    }

    private void validarDespacho(Map<String, Integer> pedidas) {
        for (Map.Entry<String, Integer> fila : pedidas.entrySet()) {
            String producto = fila.getKey();
            if (!PRECIOS.containsKey(producto)) {
                throw new IllegalArgumentException("No hay precio para " + producto);
            }
            int disponibles = unidadesDe(producto);
            if (fila.getValue() > disponibles) {
                throw new IllegalArgumentException("No hay " + fila.getValue() + " de " + producto + ". Quedan: " + disponibles);
            }
        }
    }

    public long despachar(Pedido pedido) {
        Map<String, Integer> pedidas = contarProductos(pedido);
        validarDespacho(pedidas);
        long total = 0L;
        for (Map.Entry<String, Integer> fila : pedidas.entrySet()) {
            inventario.put(fila.getKey(), unidadesDe(fila.getKey()) - fila.getValue());
            total += PRECIOS.get(fila.getKey()) * fila.getValue();
        }
        registrarCliente(pedido.getCliente());
        return total;
    }

    public void imprimirInventario() {
        for (Map.Entry<String, Integer> fila : new TreeMap<>(inventario).entrySet()) {
            System.out.println(fila.getKey() + ": " + fila.getValue());
        }
    }
}