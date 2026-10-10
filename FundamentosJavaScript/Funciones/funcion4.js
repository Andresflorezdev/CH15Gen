//envió 12mil, envió es gratis desde 150mil
//función que calcule el envió total

let envio = 2000

function Envio(monto) {
    if (monto>=150000) {
        return true
    } else {
        return false//envio
    }
}

// function Total(monto) {
//     if (Envio(monto) === true) {
//         console.log("No tienes que pagar costo de envio:", monto)
//     } else {
//         console.log("pagas costo de envio", Envio(monto), "El total es:", monto + Envio(monto))
//     }
// }

function Total(monto) { // si o si para esto se tiene que recibir true o false para que funcione
    return mensaje = Envio(monto) ? console.log("No tienes que pagar costo de envio:", monto) : console.log("pagas costo de envio", envio, "El total es:", monto + Envio(monto))
}

Total(5000)