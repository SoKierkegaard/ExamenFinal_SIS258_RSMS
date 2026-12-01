const API = 'http://127.0.0.1:3000/api';
const formulario = document.getElementById('consulta');
const entradaCodigo = document.getElementById('codigo');
const salida = document.getElementById('salida');

async function pedirJson(url, opciones = {}) {
    const r = await fetch(url, opciones);
    if (r.status === 204) return null;
    const texto = await r.text();
    let j;
    try { j = JSON.parse(texto); }
    catch { throw new Error('Respuesta no JSON: HTTP ' + r.status); }
    if (!r.ok) throw new Error(j.message || j.mensaje || j.error || 'HTTP ' + r.status);
    if (j.errors?.length) throw new Error(j.errors.map(e => e.message).join('; '));
    return j;
}

formulario.addEventListener('submit', async (evento) => {
    evento.preventDefault();

    try {
        const id = entradaCodigo.value.trim();
        const datos = await pedirJson(API + '/prestamo', {
            headers: { Accept: 'application/json' }
        });

        salida.textContent = 'Nombre: ' + datos.nombre;
    } catch (error) {
        salida.textContent = error.message;
    }
});
