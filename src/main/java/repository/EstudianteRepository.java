package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import db.Conexion;
import model.Estudiantes;

public class EstudianteRepository {

    public boolean EmailExiste(String email) {
        String sql = "SELECT id FROM estudiantes WHERE email = ? LIMIT 1";

        try (Connection connection = Conexion.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, email.trim());
            ResultSet resultSet = preparedStatement.executeQuery();

            return resultSet.next(); 

        } catch (Exception e) {
            e.printStackTrace();
            return true; 
        }
    }

    // Insertar Estudiante
    public void InsertarEstudiante(Estudiantes estudiantes) {

        if (estudiantes.getNombre() == null || estudiantes.getNombre().trim().isEmpty()) {
            System.out.println("Error: El nombre del estudiante no puede estar vacío.");
            return;
        }

        if (estudiantes.getEmail() == null || estudiantes.getEmail().trim().isEmpty()) {
            System.out.println("Error: El email del estudiante no puede estar vacío.");
            return;
        }

        if (EmailExiste(estudiantes.getEmail())) {
            System.out.println(" Error: Ya existe un estudiante registrado con ese email.");
            return;
        }
        String sql = "INSERT INTO estudiantes(nombre, email) VALUES (?,?)";

        try (Connection connection = Conexion.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, estudiantes.getNombre());
            preparedStatement.setString(2, estudiantes.getEmail());
            preparedStatement.executeUpdate();
            System.out.println("Estudiante registrado correctamente");

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Error al INSERTAR");
        }

    }

    // todos los Estudiantes

    public List<Estudiantes> ListarEstudiantes() {
        List<Estudiantes> lista = new ArrayList<>();
        String sql = "SELECT * FROM estudiantes";

        try (Connection connection = Conexion.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                Estudiantes estudiante = new Estudiantes();
                estudiante.setId(resultSet.getInt("id"));
                estudiante.setNombre(resultSet.getString("nombre"));
                estudiante.setEmail(resultSet.getString("email"));

                lista.add(estudiante);
            }

        } catch (Exception e) {
            System.out.println("Error al listar estudiantes: " + e.getMessage());
        }

        return lista;
    }

    // Buscar por ID

    public Estudiantes BuscarEstudiantePorId(int id) {
        String sql = "SELECT * FROM estudiantes WHERE id = ?";

        try (Connection connection = Conexion.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, id);

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                Estudiantes estudiante = new Estudiantes();
                estudiante.setId(resultSet.getInt("id"));
                estudiante.setNombre(resultSet.getString("nombre"));
                estudiante.setEmail(resultSet.getString("email"));
                return estudiante;
            }

        } catch (Exception e) {
            System.out.println("Error al buscar estudiante: " + e.getMessage());
        }

        return null;
    }

    // Actualizar

    public boolean ActualizarEstudiante(Estudiantes estudiante) {
        String sql = "UPDATE estudiantes SET nombre = ?, email = ? WHERE id = ?";

        try (Connection connection = Conexion.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);

            preparedStatement.setString(1, estudiante.getNombre());
            preparedStatement.setString(2, estudiante.getEmail());
            preparedStatement.setInt(3, estudiante.getId());

            int filas = preparedStatement.executeUpdate();
            return filas > 0;

        } catch (Exception e) {
            System.out.println("Error al actualizar estudiante: " + e.getMessage());
            return false;
        }
    }

    // eliminar
    public boolean EliminarEstudiante(int id) {
        String sql = "DELETE FROM estudiantes WHERE id = ?";

        try (Connection connection = Conexion.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, id);

            int filas = preparedStatement.executeUpdate();
            return filas > 0;

        } catch (Exception e) {
            System.out.println("Error al eliminar estudiante: " + e.getMessage());
            return false;
        }
    }

}
