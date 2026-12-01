const { graphqlHTTP } = require('express-graphql');

const express = require('express');
const { sequelize, Recurso } = require('./database');
const { DATE } = require('sequelize');

const app = express();
app.use(express.json());


const {
    GraphQLObjectType, GraphQLSchema, GraphQLList, GraphQLNonNull,
    GraphQLID, GraphQLString, GraphQLInt, GraphQLFloat, GraphQLBoolean
} = require('graphql');

const RecursoType = new GraphQLObjectType({
    name: 'Libro', fields: {
        id: { type: GraphQLID },
        titulo: { type: GraphQLString },
        autor: { type: GraphQLString },
        ejemplares: { type: GraphQLInt },
    }
});

const camposConsulta = {
    Libros: { type: new GraphQLList(RecursoType), resolve: () => Recurso.findAll() },
    Libro: {
        type: RecursoType, args: { id: { type: new GraphQLNonNull(GraphQLID) } },
        async resolve(_, { id }) {
            const r = await Recurso.findByPk(id);
            if (!r) throw new Error('No existe');
            return r;
        }
    },
    Libro: {
        type: new GraphQLList(RecursoType),
        args: { minimo: { type: new GraphQLNonNull(GraphQLInt) } },
        resolve: (_, { minimo }) => Recurso.findAll({
            where: { cantidad: { [Op.gte]: minimo } }
        })
    }
};





const RootQuery = new GraphQLObjectType({ name: 'Query', fields: camposConsulta });
const schema = new GraphQLSchema({ query: RootQuery});

app.use('/graphql', graphqlHTTP({ schema, graphiql: true }));

async function iniciar() {
  await sequelize.authenticate();
  await sequelize.sync();
  if (await Recurso.count() === 0) {
    await Recurso.bulkCreate([
      {titulo: 'Libro 1', autor: "pedro", ejemplares: 3 },
      {titulo: 'Libro 2', autor: "sebas", ejemplares: 5 },
      {titulo: 'Libro 3', autor: "alvaro", ejemplares: 2 },
      {titulo: 'Libro 4', autor: "josias", ejemplares: 6 },
      {titulo: 'Libro 5', autor: "valentina", ejemplares: 9 },
    ]);
  }
  app.listen(4000, () => console.log(`GRAPHQL en http://localhost:4000/graphql`));
}

iniciar().catch(err => console.error('No pude conectar a la base de datos:', err.message));
