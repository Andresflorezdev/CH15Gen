const inventario = ["Espada", "Poción", "Mapa"];

 

console.log(inventario);
console.log(inventario[0]);
console.log(inventario[2]);
console.log(inventario.length);


// Mostrar el array completo
console.log(inventario);

// Acceder a elementos
console.log(inventario[0]); // Espada
console.log(inventario[2]); // Mapa

// Cantidad de elementos
console.log(inventario.length); // 3


// PUSH → agregar al final
inventario.push("Escudo");
console.log(inventario);
// ["Espada", "Poción", "Mapa", "Escudo"]


// POP → eliminar el último
inventario.pop();
console.log(inventario);
// ["Espada", "Poción", "Mapa"]


// UNSHIFT → agregar al inicio
inventario.unshift("Armadura");
console.log(inventario);
// ["Armadura", "Espada", "Poción", "Mapa"]


// SHIFT → eliminar el primero
inventario.shift();
console.log(inventario);
// ["Espada", "Poción", "Mapa"]


// Cambiar un elemento
inventario[1] = "Escudo";
console.log(inventario);
// ["Espada", "Escudo", "Mapa"]


// SPLICE → eliminar un elemento
inventario.splice(1, 1);
console.log(inventario);
// ["Espada", "Mapa"]


// SPLICE → agregar un elemento
inventario.splice(1, 0, "Poción");
console.log(inventario);
// ["Espada", "Poción", "Mapa"]


// SPLICE → reemplazar un elemento
inventario.splice(1, 1, "Escudo");
console.log(inventario);
// ["Espada", "Escudo", "Mapa"]

