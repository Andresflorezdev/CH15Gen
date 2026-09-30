// for(inicio, condicion, actualizacion){
// bloque de codigo que se ejecutara si pasa la condicion
//}
for (let contador  = 1; contador <= 5; contador++) {
    console.log(contador);
}

//* Reccorrer arrays
const clientes = ["Andres", "Felipe", "Alejandro"]
for (const cliente of clientes){
    console.log("Bienvenido", cliente);
}

const movimientos = [35000, 120000, 8000, 45000, 60000]
for (const valor of movimientos){
    if(valor > 100000){
        console.log(valor);
    }
}