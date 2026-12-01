const { Sequelize } = require('sequelize');

const sequelize = new Sequelize("db_biblioteca", "root", "", {
    host: '127.0.0.1', dialect: 'mysql', logging: false
});
const Recurso = sequelize.define('Prestamo', {
    id: { type: Sequelize.INTEGER, primaryKey: true, autoIncrement: true },
    RU: { type: Sequelize.STRING(100), allowNull: false },
    nombre_estudiante: { type: Sequelize.STRING(100), allowNull: false },
    codigo_ejemplar: { type: Sequelize.INTEGER },
    fecha: {type: Sequelize.DATEONLY},
    fecha_limite: {type: Sequelize.DATEONLY},
    estado: {type: Sequelize.STRING, defaultValue: "disponible"},
    
}, { tableName: 'prestamos', timestamps: false });

module.exports = { sequelize, Recurso };