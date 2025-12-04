package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import db.Conexion;
import model.Inscripcion;

public class InscripcionRepository {
    

    // Insertar

    public void InsertarInscripcion(Inscripcion inscripcion, int id_curso, int id_estudiante) {
        String sql = "INSERT INTO inscripcion(id_curso, id_estudiante) VALUES (?, ?)";

        try (Connection connection = Conexion.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, id_curso);
            preparedStatement.setInt(2, id_estudiante);

            preparedStatement.executeUpdate();

            System.out.println("Inscripción agregada correctamente");

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Error al insertar inscripción");
        }
    }

    // todos los inscritos

    public List<Inscripcion> TodasLasInscripciones() {
        List<Inscripcion> lista = new ArrayList<>();
        String sql = "SELECT * FROM inscripcion";

        try (Connection connection = Conexion.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                Inscripcion ins = new Inscripcion();
                ins.setId(resultSet.getInt("id"));
                ins.setId_curso(resultSet.getInt("id_curso"));
                ins.setId_estudiante(resultSet.getInt("id_estudiante"));
                lista.add(ins);
            }

        } catch (Exception e) {
            System.out.println("Error al listar inscripciones: " + e.getMessage());
        }

        return lista;
    }

    // Buscar por id

    public Inscripcion BuscarInscripcionPorId(int id) {
        String sql = "SELECT * FROM inscripcion WHERE id = ?";

        try (Connection connection = Conexion.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, id);

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                Inscripcion ins = new Inscripcion();
                ins.setId(resultSet.getInt("id"));
                ins.setId_curso(resultSet.getInt("id_curso"));
                ins.setId_estudiante(resultSet.getInt("id_estudiante"));
                return ins;
            }

        } catch (Exception e) {
            System.out.println("Error al buscar inscripción: " + e.getMessage());
        }

        return null;
    }

    // actualizar

    public boolean ActualizarInscripcion(Inscripcion inscripcion) {
        String sql = "UPDATE inscripcion SET id_curso = ?, id_estudiante = ? WHERE id = ?";

        try (Connection connection = Conexion.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);

            preparedStatement.setInt(1, inscripcion.getId_curso());
            preparedStatement.setInt(2, inscripcion.getId_estudiante());
            preparedStatement.setInt(3, inscripcion.getId());

            int filas = preparedStatement.executeUpdate();
            return filas > 0;

        } catch (Exception e) {
            System.out.println("Error al actualizar inscripción: " + e.getMessage());
            return false;
        }
    }

    // Eliminar

    public boolean EliminarInscripcion(int id) {
        String sql = "DELETE FROM inscripcion WHERE id = ?";

        try (Connection connection = Conexion.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, id);

            int filas = preparedStatement.executeUpdate();
            return filas > 0;

        } catch (Exception e) {
            System.out.println("Error al eliminar inscripción: " + e.getMessage());
            return false;
        }
    }

}
