const express = require('express');
const { sequelize, Recurso } = require('./database');
const { DATE } = require('sequelize');

const app = express();
const PUERTO = 3000;

app.use(express.json());

app.get('/api/prestamo', async (req, res) => {
  const where = {};
  if (req.query.estado) where.estado = req.query.estado;
  res.json(await Recurso.findAll({ where }));
});

app.post('/api/prestamo', async (req, res) => {
  const { RU, nombre_estudiante, codigo_ejemplar } = req.body || {};
  const fechahoy=new Date();
  const fecha3=fechahoy.setDate(fechahoy.getDate()+3); 
  const nuevo = await Recurso.create({ RU, nombre_estudiante, codigo_ejemplar, fechahoy, fecha3,estado: "prestado"});
  res.status(201).json(nuevo);
});

// PUT o PATCH /api/recursos/A1 
async function actualizar(req, res) {
  const r = await Recurso.findOne({ where: { codigo: req.params.codigo } });
  if (!r) return res.status(404).json({ error: 'No existe ' + req.params.codigo });
  const cambios = {};
  for (const campo of ['nombre', 'estado']) {
    if (req.body[campo] !== undefined) cambios[campo] = req.body[campo];
  }
  cambios['estado']==="devuelto";
  res.json(await r.update(cambios));
}
app.put('/api/recursos/:codigo', actualizar);
app.patch('/api/recursos/:codigo', actualizar);

// JSON mal escrito en el cuerpo
app.use((err, req, res, next) => res.status(400).json({ error: 'JSON invalido' }));

async function iniciar() {
  await sequelize.authenticate();
  await sequelize.sync();
  if (await Recurso.count() === 0) {
    await Recurso.bulkCreate([
      { RU: '111-552', nombre_estudiante: 'Pedro' },
      { RU: '111-553', nombre_estudiante: 'Sebas' },
      { RU: '111-554', nombre_estudiante: 'valentina' },
      { RU: '111-555', nombre_estudiante: 'laura' },
      { RU: '111-556', nombre_estudiante: 'josias' },
      { RU: '111-557', nombre_estudiante: 'esteban' },
    ]);
  }
  app.listen(PUERTO, () => console.log(`REST en http://localhost:${PUERTO}/api/prestamo`));
}

iniciar().catch(err => console.error('No pude conectar a la base de datos:', err.message));
