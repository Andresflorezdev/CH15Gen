
const nombre = "Andres Florez";
const ciudad = "Medellin";
const edad = 19;
const empleo = true;
const dominar = "Java";
const meses = 12 * edad

const suma = edad + 1;

//console.log("");
console.log(`\n
    ==============CARNET GENERATION================
    Nombre: ${nombre}
    Ciudad: ${ciudad}
    Edad: ${edad} (${meses} meses)
    Busca su primer empleo tech: ${empleo}
    Quiere dominar: ${dominar}
    ===============================================
    Tipos: ${typeof nombre}, ${typeof edad}, ${typeof empleo}
    
    ¡Feliz cumpleaños, ${nombre}!
    Ahora tienes ${suma} años.
    `);

