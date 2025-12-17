use universidad_db;

// 1. Listar todos los departamentos
db.deptos.find().pretty();

// 2. Profesores por departamento (Redes)
db.profesores.find({ deptoId: "6942c627deef5e2f62534d30" }).pretty();

// 3. Cursos por profesor (Carlos Andrade)
db.cursos.find({ profId: "6942c6b6deef5e2f62534d31" }).pretty();

// 4. Contar cursos por nivel
db.cursos.aggregate([
  { $group: { _id: "$nivel", total: { $sum: 1 } } }
]);

// 5. Buscar profesores por nombre (regex: contiene "ma", no sensible a mayúsculas)
db.profesores.find({
  nombre: { $regex: "ma", $options: "i" }
}).pretty();
