let numero1 = 4
let numero2 = 30

function sumar (num1, num2) {
    return num1 + num2
}

function restar (num1, num2) {
    return num1 - num2
}

function multiply (num1, num2) {
    return num1 * num2
}

function divide (num1, num2) {
    if (num2 === 0) {
        return "Invalido"
    }
    return num1 / num2
}

console.log(sumar(numero1, numero2))
console.log(restar(numero1, numero2))
console.log(multiply(numero1, numero2))
console.log(divide(numero1, numero2))