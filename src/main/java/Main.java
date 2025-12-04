import repository.CategoriaRepository;
import repository.CursosRepository;
import repository.EstudianteRepository;
import repository.InscripcionRepository;

import java.util.List;
import java.util.Scanner;

import model.Categorias;
import model.Cursos;
import model.Estudiantes;
import model.Inscripcion;

public class Main {

    public static void main(String[] args) {

        CategoriaRepository categoriaRepository = new CategoriaRepository();
        CursosRepository cursosRepository = new CursosRepository();
        EstudianteRepository estudianteRepository = new EstudianteRepository();
        InscripcionRepository inscripcionRepository = new InscripcionRepository();
        Scanner scanner = new Scanner(System.in);

        int opcionC;

        do {
            System.out.println("\n Curso Online");
            System.out.println("1. Categorias");
            System.out.println("2. Cursos");
            System.out.println("3. Estudiantes");
            System.out.println("4. Inscripciones");
            System.out.println("0. Salir");
            System.out.print("Seleccione opción: ");
            opcionC = scanner.nextInt();
            scanner.nextLine();

            switch (opcionC) {
                case 1:
                    int opcionCategoria;
                    do {

                        System.out.println("\n-Categorias");
                        System.out.println("1. Añadir Categoria");
                        System.out.println("2. Buscar Categoria por ID");
                        System.out.println("3. Todas las Categorias");
                        System.out.println("4. Actualizar Categoria");
                        System.out.println("5. Eliminar Categoria");
                        System.out.println("0. Volver");
                        System.out.print("Seleccione la opcion que quieres: ");
                        opcionCategoria = scanner.nextInt();
                        scanner.nextLine();

                        switch (opcionCategoria) {
                            case 1:

                                System.out.print("Nombre de la categoria: ");
                                String NombreCategoria = scanner.nextLine();

                                Categorias categorias = new Categorias(NombreCategoria);
                                categoriaRepository.InsertarCategoria(categorias);

                                break;
                            case 2:

                                System.out.print("Ingrese el ID de la categoria: ");
                                int IdCategoria = scanner.nextInt();

                                Categorias categoria = categoriaRepository.BuscacarCategoriaId(IdCategoria);

                                if (categoria != null) {
                                    System.out.println("\nCategorias");
                                    System.out.println("ID: " + categoria.getId());
                                    System.out.println("Nombre de la categoria: " + categoria.getNombre());

                                }

                                break;
                            case 3:

                                List<Categorias> lista = CategoriaRepository.TodasLasCategorias();

                                if (lista.isEmpty()) {
                                    System.out.println("No hay categorías registradas.");
                                } else {

                                    for (Categorias cat : lista) {

                                        System.out.println("ID: " + cat.getId());
                                        System.out.println("Nombre: " + cat.getNombre());
                                        System.out.println("-------------------------------------------");
                                    }
                                }

                                break;
                            case 4:

                                System.out.println("Ingrese el ID que desea actualizar: ");
                                int idActualizarCategoria = scanner.nextInt();
                                scanner.nextLine(); // limpiar buffer después de nextInt()

                                Categorias categoriaActualizar = categoriaRepository
                                        .BuscacarCategoriaId(idActualizarCategoria);

                                if (categoriaActualizar != null) {

                                    System.out.print("Ingrese el nuevo Nombre: ");
                                    String nuevoNombre = scanner.nextLine();

                                    categoriaActualizar.setNombre(nuevoNombre);

                                    boolean actualizado = categoriaRepository.ActualizarCategoria(categoriaActualizar);

                                    if (actualizado) {
                                        System.out.println("\nCategoría actualizada correctamente:");
                                        System.out.println("ID: " + categoriaActualizar.getId());
                                        System.out.println("Nombre: " + categoriaActualizar.getNombre());
                                    } else {
                                        System.out.println("Error al actualizar la categoría.");
                                    }

                                } else {
                                    System.out.println(
                                            "\nNo se encontró ninguna categoría con ID " + idActualizarCategoria);
                                }

                                break;

                            case 5:

                                System.out.println("Que Categoria desea eliminar (ID)");
                                int EliminarCategoria = scanner.nextInt();

                                Categorias EliminarCategorias = categoriaRepository
                                        .EliminarCategoria(EliminarCategoria);

                                break;

                            default:
                                break;
                        }

                    } while (opcionCategoria != 0);
                    scanner.close();

                    break;
                case 2:

                    int opcionCurso;

                    do {

                        System.out.println("\n Cursos");
                        System.out.println("1. Añadir Curso");
                        System.out.println("2. Buscar Curso por ID");
                        System.out.println("3. Todos los Cursos");
                        System.out.println("4. Actualizar Cursos");
                        System.out.println("5. Eliminar Curso");
                        System.out.println("0. Volver");
                        System.out.print("Seleccione la opcion que quieres: ");
                        opcionCurso = scanner.nextInt();
                        scanner.nextLine();

                        switch (opcionCurso) {
                            case 1:

                                System.out.println("ID de la categoria: ");
                                int IdCategoria = scanner.nextInt();

                                scanner.nextLine();

                                System.out.println("Titulo del curso: ");
                                String TituloCurso = scanner.nextLine();

                                System.out.println("Descripcion del curso: ");
                                String descipcionCurso = scanner.nextLine();

                                Cursos cursos = new Cursos(IdCategoria, TituloCurso, descipcionCurso);
                                cursosRepository.InsertarCurso(cursos, IdCategoria);

                                break;
                            case 2:

                                System.out.print("Ingrese el ID del curso: ");
                                int id_curso = scanner.nextInt();

                                Cursos cursosID = cursosRepository.BuscacarCursosId(id_curso);

                                if (cursosID != null) {
                                    System.out.println("\nCursos");
                                    System.out.println("ID: " + cursosID.getId());
                                    System.out.println("ID_categoria: " + cursosID.getId_categoria());
                                    System.out.println("Titulo: " + cursosID.getTitulo());
                                    System.out.println("Descripcion: " + cursosID.getDescripcion());

                                }

                                break;
                            case 3:

                                List<Cursos> lista = CursosRepository.TodosLosCursos();

                                if (lista.isEmpty()) {
                                    System.out.println("No hay cursos registrados.");
                                } else {

                                    System.out.printf("%-5s %-15s %-25s %-40s\n",
                                            "ID", "ID Categoría", "Título", "Descripción");
                                    System.out.println(
                                            "--------------------------------------------------------------------------------------------");

                                    for (Cursos c : lista) {
                                        System.out.printf("%-5d %-15d %-25s %-40s\n",
                                                c.getId(),
                                                c.getId_categoria(),
                                                c.getTitulo(),
                                                c.getDescripcion());
                                    }
                                }

                                break;
                            case 4:

                                System.out.println("Ingrese el ID que desea actualizar");
                                int IdActualizar = scanner.nextInt();
                                scanner.nextLine(); // ← Limpia buffer después de nextInt

                                Cursos cursosActualizar = cursosRepository.BuscacarCursosId(IdActualizar);

                                if (cursosActualizar != null) {

                                    System.out.print("Ingrese el ID de la nueva categoría: ");
                                    int NuevaCategoria = scanner.nextInt();
                                    scanner.nextLine();
                                    System.out.print("Ingrese el nuevo título: ");
                                    String nuevoTitulo = scanner.nextLine();

                                    System.out.print("Ingrese la nueva descripción: ");
                                    String nuevaDescripcion = scanner.nextLine();

                                    cursosActualizar.setId_categoria(NuevaCategoria);
                                    cursosActualizar.setTitulo(nuevoTitulo);
                                    cursosActualizar.setDescripcion(nuevaDescripcion);

                                    boolean actualizado = cursosRepository.ActualizarCursos(cursosActualizar);

                                    if (actualizado) {
                                        System.out.println("\nCurso actualizado correctamente:");
                                        System.out.println("ID: " + cursosActualizar.getId());
                                        System.out.println("ID_categoria: " + cursosActualizar.getId_categoria());
                                        System.out.println("Título: " + cursosActualizar.getTitulo());
                                        System.out.println("Descripción: " + cursosActualizar.getDescripcion());

                                        System.out.println("Actualizado correctamente");

                                    } else {
                                        System.out.println("Error al actualizar el curso.");
                                    }

                                } else {
                                    System.out.println("\nNo se encontró ningún curso con ID: " + IdActualizar);
                                }

                                break;
                            case 5:

                                System.out.println("Ingrese el ID del Curso que deseas eliminar ");
                                int idCursoEliminar = scanner.nextInt();

                                Cursos EliminarCurso = cursosRepository.EliminarCursos(idCursoEliminar);

                                break;
                            default:
                                break;
                        }
                    } while (opcionCurso != 0);
                    scanner.close();
                    break;
                case 3:
                    int opcionEstudiante;

                    do {

                        System.out.println("\nEstudiantes");
                        System.out.println("1. Añadir Estudiante");
                        System.out.println("2. Buscar Estudiante por ID");
                        System.out.println("3. Todos los Estudiantes");
                        System.out.println("4. Actualizar Estudiantes");
                        System.out.println("5. Eliminar Estudiante");
                        System.out.println("0. Volver");
                        System.out.print("Seleccione la opcion que quieres: ");
                        opcionEstudiante = scanner.nextInt();
                        scanner.nextLine();
                        switch (opcionEstudiante) {

                            case 1:
                                System.out.println("Nombre del estudiante: ");
                                String NombreEstudiante = scanner.nextLine();

                                System.out.println("Email Estudiante: ");
                                String EmailEstudiante = scanner.nextLine();

                                Estudiantes estudiantes = new Estudiantes(NombreEstudiante, EmailEstudiante);
                                estudianteRepository.InsertarEstudiante(estudiantes);

                                break;
                            case 2:
                                System.out.print("Ingrese ID: ");
                                int idBuscar = scanner.nextInt();
                                scanner.nextLine();

                                Estudiantes estBuscado = estudianteRepository.BuscarEstudiantePorId(idBuscar);

                                if (estBuscado != null) {
                                    System.out.println("ID: " + estBuscado.getId());
                                    System.out.println("Nombre: " + estBuscado.getNombre());
                                    System.out.println("Email: " + estBuscado.getEmail());
                                } else {
                                    System.out.println("No existe un estudiante con ese ID.");
                                }

                                break;
                            case 3:
                                System.out.println("\nESTUDIANTES");
                                List<Estudiantes> lista = estudianteRepository.ListarEstudiantes();

                                if (lista.isEmpty()) {
                                    System.out.println("No hay estudiantes registrados.");
                                } else {
                                    for (Estudiantes est : lista) {
                                        System.out.println("ID: " + est.getId() +
                                                " | Nombre: " + est.getNombre() +
                                                " | Email: " + est.getEmail());
                                    }
                                }

                                break;
                            case 4:
                                System.out.print("Ingrese ID del estudiante: ");
                                int idEditar = scanner.nextInt();
                                scanner.nextLine();

                                Estudiantes estEditar = estudianteRepository.BuscarEstudiantePorId(idEditar);

                                if (estEditar != null) {
                                    System.out.print("Nuevo nombre: ");
                                    String nuevoNombre = scanner.nextLine();

                                    System.out.print("Nuevo email: ");
                                    String nuevoEmail = scanner.nextLine();

                                    estEditar.setNombre(nuevoNombre);
                                    estEditar.setEmail(nuevoEmail);

                                    boolean actualizado = estudianteRepository.ActualizarEstudiante(estEditar);

                                    if (actualizado) {
                                        System.out.println("Estudiante actualizado correctamente.");
                                    } else {
                                        System.out.println("Error al actualizar el estudiante.");
                                    }

                                } else {
                                    System.out.println("No se encontró el estudiante.");
                                }

                                break;
                            case 5:
                                System.out.print("Ingrese ID del estudiante a eliminar: ");
                                int idEliminar = scanner.nextInt();
                                scanner.nextLine();

                                boolean eliminado = estudianteRepository.EliminarEstudiante(idEliminar);

                                if (eliminado) {
                                    System.out.println("Estudiante eliminado correctamente.");
                                } else {
                                    System.out.println("No se pudo eliminar. ¿Existe ese ID?");
                                }
                                break;
                            default:
                                break;

                        }

                    } while (opcionEstudiante != 0);
                    scanner.close();

                    break;
                case 4:
                    int opcionInscripcion;
                    do {

                        System.out.println("\nIncripciones");
                        System.out.println("1.Registrar inscripción");
                        System.out.println("2.Buscar inscripción por ID");
                        System.out.println("3.Listar todas las inscripciones");
                        System.out.println("4.Actualizar inscripción");
                        System.out.println("5.Eliminar inscripción");
                        System.out.println("0.Volver");
                        System.out.print("Seleccione la opcion que quieres: ");
                        opcionInscripcion = scanner.nextInt();
                        scanner.nextLine();
                        switch (opcionInscripcion) {
                            case 1:
                                System.out.print("ID del curso: ");
                                int idCurso = scanner.nextInt();

                                System.out.print("ID del estudiante: ");
                                int idEstudiante = scanner.nextInt();
                                scanner.nextLine();

                                Inscripcion nueva = new Inscripcion(idCurso, idEstudiante);
                                inscripcionRepository.InsertarInscripcion(nueva, idCurso, idEstudiante);

                                break;
                            case 2:
                                System.out.print("Ingrese ID: ");
                                int idBuscar = scanner.nextInt();

                                Inscripcion buscada = inscripcionRepository.BuscarInscripcionPorId(idBuscar);

                                if (buscada != null) {
                                    System.out.println("ID: " + buscada.getId());
                                    System.out.println("ID Curso: " + buscada.getId_curso());
                                    System.out.println("ID Estudiante: " + buscada.getId_estudiante());
                                } else {
                                    System.out.println("No se encontró inscripción con ese ID.");
                                }

                                break;
                            case 3:

                                List<Inscripcion> lista = inscripcionRepository.TodasLasInscripciones();

                                if (lista.isEmpty())
                                    System.out.println("No hay inscripciones.");
                                else
                                    for (Inscripcion ins : lista) {
                                        System.out.println("ID: " + ins.getId());
                                        System.out.println("ID Curso: " + ins.getId_curso());
                                        System.out.println("ID Estudiante: " + ins.getId_estudiante());
                                        System.out.println("----------------------------------");
                                    }

                                break;
                            case 4:

                                System.out.print("Ingrese ID de la inscripción: ");
                                int idAct = scanner.nextInt();

                                Inscripcion insAct = inscripcionRepository.BuscarInscripcionPorId(idAct);

                                if (insAct != null) {
                                    System.out.print("Nuevo ID de curso: ");
                                    int nuevoCurso = scanner.nextInt();

                                    System.out.print("Nuevo ID de estudiante: ");
                                    int nuevoEst = scanner.nextInt();

                                    insAct.setId_curso(nuevoCurso);
                                    insAct.setId_estudiante(nuevoEst);

                                    boolean ok = inscripcionRepository.ActualizarInscripcion(insAct);

                                    if (ok)
                                        System.out.println("Inscripción actualizada.");
                                    else
                                        System.out.println("Error al actualizar.");
                                } else {
                                    System.out.println("No existe una inscripción con ese ID.");
                                }

                                break;
                            case 5:
                                System.out.println("\n--- ELIMINAR INSCRIPCIÓN ---");
                                System.out.print("Ingrese ID: ");
                                int idDel = scanner.nextInt();

                                if (inscripcionRepository.EliminarInscripcion(idDel))
                                    System.out.println("Inscripción eliminada.");
                                else
                                    System.out.println("No se pudo eliminar.");

                                break;
                        }

                    } while (opcionInscripcion != 0);

                    break;
            }

        } while (opcionC != 0);
        scanner.close();
    }
}