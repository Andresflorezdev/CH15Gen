// Parte 1
console.log("\n============Inicio Parte1======================================");
const nombreUser = "Andres";
const ciudadEntrega = "Medellin";
let suscripcionRappi = true;

//concatenacion y impresion
console.log("\nHola " + nombreUser + ", tu pedido a domicio en " + ciudadEntrega, "\n");
console.log("============Fin Parte1=========================================\n");

// Parte 2
console.log("\n============Inicio Parte2======================================");
let listaComida = ["Hamburguesa", "Papas", "Gaseosa"];
console.log("\nMi lista de productos:", "\n", listaComida);
console.log("\nPrimer elemento de la lista de comida:", listaComida[0]);

// agregar producto
listaComida.push("Postre");
console.log("\nLista Actualizada: " + listaComida);

// Quitar producto
listaComida.pop();
console.log("\nLista actualizada: " + listaComida);

// total de productos
console.log("\nTotal de productos: ", listaComida.length, "\n");
console.log("============Fin Parte2=========================================\n");

// Parte 3
console.log("\n============Inicio Parte3======================================");
const ordenPedido = {
    comprador: nombreUser,
    destino: ciudadEntrega,
    items: listaComida,
    OrdenEstado: "En preparacion"
};

// Imprimir pedido completo
console.log("\n",ordenPedido);

// Mostrar o acceder solo al comprador
console.log("Comprador: ", ordenPedido.comprador);

// Cambiar estado de pedido
ordenPedido.OrdenEstado = "En camino"
console.log("\n",ordenPedido);

//Reto de anidacion: imprimir solo el primer producto del pedido, accediendo desde la ficha del pedido hasta su lista
console.log("Primer item de la orden: ", ordenPedido.items[0]);
console.log("============Fin Parte3=========================================\n");

// Parte 4
console.log("\n============Inicio Parte4======================================");
// Trampa demostrada y resuelta
// Si sumas "28000" + 4000 sin convertir, JavaScript concatena el texto dando: "280004000"

let subtotalText = "28000";
let costoEnvio = 4000;
const porcentaje = 0.10;

let totalConError = subtotalText + costoEnvio;
console.log("\nResultado incorrecto (concatenacion): ", totalConError);

// Solucion del error en la parte 4
let subtotalProductos = Number(subtotalText);
let valorTotal = subtotalProductos + costoEnvio

console.log("Total a pagar por el pedido de " + ordenPedido.comprador + "$" + valorTotal);
console.log("============Fin Parte4=========================================\n");

// Preguntas Del Taller

