const calculadora = {
  //  Método: función dentro de un objeto
  sumar: function(a, b) {
    return a + b;
  },

  //  Sintaxis moderna (ES6+)
  restar(a, b) {
    return a - b;
  }
};


// Invocar métodos — con paréntesis ()
console.log(calculadora.sumar(10, 5));  // 15
console.log(calculadora.restar(10, 3)); // 7