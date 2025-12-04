package repository;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import db.Conexion;
import model.Categorias;

public class CategoriaRepository {

    // Insertar

    public void InsertarCategoria(Categorias categorias) {


        if (categorias.getNombre() == null || categorias.getNombre().trim().isEmpty()) {
            System.out.println("Error: el nombre de la categoría no puede estar vacío.");
            return;
        }

        String sql = "INSERT INTO categoria(nombre) VALUES (?)";

        try (Connection connection = Conexion.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, categorias.getNombre().trim());
            preparedStatement.executeUpdate();

            System.out.println("✔ Categoría registrada correctamente");

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("❌ Error al insertar categoría");
        }
    }

    // Actualizar

    public boolean ActualizarCategoria(Categorias categorias) {
        String sql = "UPDATE categoria SET nombre = ? WHERE id =?";

        try (Connection connection = Conexion.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);

            preparedStatement.setString(1, categorias.getNombre());
            preparedStatement.setInt(2, categorias.getId());

            int filasActualizadas = preparedStatement.executeUpdate();
            return filasActualizadas > 0;

        } catch (Exception e) {
            System.out.println("Error al actualizar las Categorias: " + e.getMessage());
            return false;
        }

    }

    // Categorias

    public static List<Categorias> TodasLasCategorias() {
        String sql = "SELECT * FROM categoria";
        List<Categorias> Categoria = new ArrayList<>();

        try (Connection connection = Conexion.getConnection()) {

            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);

            while (resultSet.next()) {
                Categoria.add(new Categorias(
                        resultSet.getInt("ID"),
                        resultSet.getString("Nombre")

                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Error");
        }

        return Categoria;
    }

    // Buscar

    public Categorias BuscacarCategoriaId(int id) {
        String sql = "SELECT * FROM categoria WHERE id= ?";
        try (Connection connection = Conexion.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, id);

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                Categorias categoria = new Categorias();
                categoria.setId(resultSet.getInt("ID"));
                categoria.setNombre(resultSet.getString("nombre"));

                return categoria;
            }

        } catch (Exception e) {
            e.printStackTrace();
            System.out.println("Error al buscar la categoria");
        }

        return null;

    }

    // Eliminar

    public Categorias EliminarCategoria(int id) {
        String sql = ("DELETE FROM categoria WHERE id = ?");
        try (Connection connection = Conexion.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);

            preparedStatement.setInt(1, id);
            preparedStatement.executeUpdate();
            System.out.println("Categoria Eliminada");

        } catch (Exception e) {
            System.out.println("No se pudo eliminar la categoria");
            e.printStackTrace();
        }

        return null;

    }

}
