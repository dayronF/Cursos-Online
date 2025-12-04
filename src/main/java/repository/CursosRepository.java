package repository;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import db.Conexion;

import model.Cursos;

public class CursosRepository {

    
    // Crear un curso
    public void InsertarCurso(Cursos cursos, int id_categoria) {

           if (id_categoria <= 0) {
        System.out.println("Error: Debe seleccionar una categoría válida.");
        return;
    }

      
        String sql = "INSERT INTO cursos(id_categoria, titulo, descripcion) VALUES (?,?,?) ";

        try (Connection connection = Conexion.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, id_categoria);
            preparedStatement.setString(2, cursos.getTitulo());
            preparedStatement.setString(3, cursos.getDescripcion());
            preparedStatement.executeUpdate();

            System.out.println("Curso creado correctamente");
        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Error al INSERTAR");
        }

    };

    // todos los Cursos

    public static List<Cursos> TodosLosCursos() {

        String sql = "SELECT * FROM cursos";
        List<Cursos> Curso = new ArrayList<>();

        try (Connection connection = Conexion.getConnection()) {

            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);

            while (resultSet.next()) {
                Curso.add(new Cursos(
                        resultSet.getInt("ID"),
                        resultSet.getInt("ID_CATEGORIA"),
                        resultSet.getString("TITULO"),
                        resultSet.getString("DESCRIPCION")

                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Error");
        }

        return Curso;
    }

    // Buscar por id

    public Cursos BuscacarCursosId(int id) {
        String sql = "SELECT * FROM cursos WHERE id = ?";

        try (Connection connection = Conexion.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, id);

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                Cursos cursos = new Cursos();
                cursos.setId(resultSet.getInt("ID"));
                cursos.setId_categoria(resultSet.getInt("ID_CATEGORIA"));
                cursos.setTitulo(resultSet.getString("TITULO"));
                cursos.setDescripcion(resultSet.getString("DESCRIPCION"));

                return cursos;
            }

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Error al buscar los cursos");
        }
        return null;

    }

    // actualizar

    public boolean ActualizarCursos(Cursos cursos) {
        String sql = "UPDATE cursos SET id_categoria = ?, titulo =?, descripcion =? WHERE id = ?";

        try (Connection connection = Conexion.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, cursos.getId_categoria());
            preparedStatement.setString(2, cursos.getTitulo());
            preparedStatement.setString(3, cursos.getDescripcion());
            preparedStatement.setInt(4, cursos.getId());

            int filasActualizadas = preparedStatement.executeUpdate();
            return filasActualizadas > 0;

        } catch (Exception e) {
            System.out.println("Error al actualizar el curso " + e.getMessage());
            return false;
        }

    }

    // eliminar

    public Cursos EliminarCursos(int id) {
        String sql = "DELETE FROM cursos WHERE id =?";
        try (Connection connection = Conexion.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();
            System.out.println("Curso Eliminado");

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;

    }

}
