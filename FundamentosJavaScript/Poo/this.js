const persona = {
  nombre: "Lucía",
  edad:   24,

  saludar() {
    // "this" → hace referencia a "persona"
    return `Hola, soy ${this.nombre} y tengo ${this.edad} años`;
  },

  cumplirAnos() {
    this.edad++;   // modifica la propiedad del objeto
    return `¡Feliz cumpleaños! Ahora tengo ${this.edad} años`;
  }
};

console.log(persona.saludar());
console.log(persona.cumplirAnos());