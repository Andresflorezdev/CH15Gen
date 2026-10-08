//  Un molde para crear N personas

function Persona(nombre, edad) {
  this.nombre = nombre;
  this.edad   = edad;
}

const p1 = new Persona("Ana",  28);
const p2 = new Persona("Luis", 34);

console.log(p1.nombre);
console.log(p2.edad);