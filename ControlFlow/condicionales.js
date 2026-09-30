//* Sintaxis basica
// if (condicion){
//    el bloque de codig a ejecutar si la condicion es true
// }

const saldo = 50000;
const monto = 80000;

// if simple
if (monto > saldo){
    console.log("Ey! el monto supera el saldo");
}

// if / else
if (monto <= saldo){
    console.log("Transferencia aceptada");
} else{
    console.log("Saldo insuficiente");
}

// if - else if - else
const saldoAhorro = 564000;
if (saldoAhorro >= 300000) {
    console.log("Client VIP");
} else if (saldoAhorro >= 600000) {
    console.log("no es VIP");
} else {
    console.log("VIP nulo");
}