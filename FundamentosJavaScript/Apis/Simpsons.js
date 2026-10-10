async function ObtenerSimpsons() {
    const respuesta1 = await fetch("https://thesimpsonsapi.com/api/characters/1");
    const datos1 = await respuesta1.json();
    console.log(datos1);
}
ObtenerSimpsons();