//  Una persona como objeto

const persona = {

  nombre: "Ana",
  edad:   28,
  email:  "ana@gmail.com",
  ciudad: "Bogotá"
};

// Todo en un único lugar coherente


const perro = {            // ← objeto literal
  nombre: "Firulais",   // ← propiedad: string
  raza:   "Labrador",   // ← propiedad: string
  edad:   3,             // ← propiedad: number
  estaVacunado: true    // ← propiedad: boolean
};

console.log(perro.nombre);  // "Firulais"
console.log(perro.edad);    // 3

const auto = {
  marca:  "Renault",
  modelo: "Logan",
  año:    2022
};

console.log(auto.marca);  // "Renault"
console.log(auto.año);    // 2022