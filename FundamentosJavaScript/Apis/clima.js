async function obtenerClima() {
  const respuesta = await fetch("https://api.open-meteo.com/v1/forecast?latitude=4.6&longitude=-74.1&current=temperature_2m");
  const datos = await respuesta.json();
  console.log(datos);
}
obtenerClima();
