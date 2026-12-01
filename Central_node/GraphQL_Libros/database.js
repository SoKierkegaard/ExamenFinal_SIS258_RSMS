const { Sequelize } = require('sequelize');

const sequelize = new Sequelize("db_biblioteca", "root", "", {
    host: '127.0.0.1', dialect: 'mysql', logging: false
});
const Recurso = sequelize.define('Libro', {
    id: { type: Sequelize.INTEGER, primaryKey: true, autoIncrement: true },
    titulo: { type: Sequelize.STRING(100), allowNull: false },
    autor: { type: Sequelize.STRING(100), allowNull: false },
    ejemplares: { type: Sequelize.INTEGER, allowNull: false }
}, { tableName: 'libros', timestamps: false });


module.exports = { sequelize, Recurso };