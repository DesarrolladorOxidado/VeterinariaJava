package com.guille.persistencia.dao;

import com.guille.modelos.TipoDocumento;
import com.guille.modelos.Veterinario;
import com.guille.persistencia.ConexionBD;
import org.springframework.stereotype.Repository;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Repository
public class VeterinarioDAO extends Dao{

    public VeterinarioDAO(ConexionBD conexionBD){
        super(conexionBD);
    }


    public List<Veterinario> obtenerVeterinariosActivos() throws SQLException {

        List<Veterinario> veterinarios = new ArrayList<>();

        String sql = "SELECT V.*, TD.descripcion_documento FROM veterinarios V INNER JOIN tipos_documentos TD ON V.tipo_documento_veterinario = TD.id_tipo_documento WHERE V.activo_veterinario = true";


        try (Connection connection = this.conexionBD.obtenerConexion(); PreparedStatement statement = connection.prepareStatement(sql); ResultSet resultado = statement.executeQuery()){

            while ( resultado.next()){
                int id = resultado.getInt("id_veterinario");
                String nombre = resultado.getString("nombre_veterinario");
                String apellido = resultado.getString("apellido_veterinario");
                String tipoDocumentoST = resultado.getString("tipo_documento_veterinario");
                String descripcionTipoDocumentoST = resultado.getString("descripcion_documento");
                String numeroDocumento = resultado.getString("numero_documento_veterinario");
                String telefono = resultado.getString("telefono_veterinario");
                String matricula = resultado.getString("matricula_veterinario");
                LocalDateTime fechaAlta = resultado.getObject("fecha_alta_veterinario",LocalDateTime.class);
                boolean activo = resultado.getBoolean("activo_veterinario");


                TipoDocumento tipo = new TipoDocumento(tipoDocumentoST,descripcionTipoDocumentoST);

                Veterinario veterinario = new Veterinario(id,nombre,apellido,tipo,numeroDocumento,telefono,fechaAlta,matricula,activo);

                veterinarios.add(veterinario);
            }
        }

        return veterinarios;
    }

    public Veterinario obtenerVeterinarioPorDocumento(TipoDocumento tipoDocumento, String numeroDocumento) throws SQLException{

        Veterinario veterinario = null;

        try( Connection connection = this.conexionBD.obtenerConexion(); PreparedStatement statement = connection.prepareStatement("SELECT * FROM veterinarios WHERE tipo_documento_veterinario = ? AND  numero_documento_veterinario = ?" )){

            statement.setString(1, tipoDocumento.getIdTipoDocumento());
            statement.setString(2,numeroDocumento);

            try( ResultSet resultado = statement.executeQuery()){
                if ( resultado.next()){
                    int id = resultado.getInt("id_veterinario");
                    String nombre = resultado.getString("nombre_veterinario");
                    String apellido = resultado.getString("apellido_veterinario");
                    String telefono = resultado.getString("telefono_veterinario");
                    String matricula = resultado.getString("matricula_veterinario");
                    LocalDateTime fechaAlta = resultado.getObject("fecha_alta_veterinario",LocalDateTime.class);
                    boolean activo = resultado.getBoolean("activo_veterinario");

                    veterinario = new Veterinario(id,nombre,apellido,tipoDocumento,numeroDocumento,telefono,fechaAlta,matricula,activo);

                }
            }

        }

        return veterinario;
    }

    public Veterinario obtenerVeterinarioPorMatricula(String matricula) throws SQLException{

        Veterinario veterinario = null;
        String sql = "SELECT V.*, TD.descripcion_documento FROM veterinarios V INNER JOIN tipos_documentos TD ON V.tipo_documento_veterinario = TD.id_tipo_documento WHERE V.matricula_veterinario = ?";

        try( Connection connection = this.conexionBD.obtenerConexion(); PreparedStatement statement = connection.prepareStatement(sql )){

            statement.setString(1, matricula);

            try( ResultSet resultado = statement.executeQuery()){
                if ( resultado.next()){
                    int id = resultado.getInt("id_veterinario");
                    String nombre = resultado.getString("nombre_veterinario");
                    String apellido = resultado.getString("apellido_veterinario");
                    String telefono = resultado.getString("telefono_veterinario");
                    String tipoDocumentoST = resultado.getString("tipo_documento_veterinario");
                    String descripcionTipoDocumentoST = resultado.getString("descripcion_documento");
                    String numeroDocumento = resultado.getString("numero_documento_veterinario");
                    LocalDateTime fechaAlta = resultado.getObject("fecha_alta_veterinario",LocalDateTime.class);
                    boolean activo = resultado.getBoolean("activo_veterinario");

                    TipoDocumento tipoDocumento = new TipoDocumento(tipoDocumentoST,descripcionTipoDocumentoST);

                    veterinario = new Veterinario(id,nombre,apellido,tipoDocumento,numeroDocumento,telefono,fechaAlta,matricula,activo);

                }
            }

        }

        return veterinario;
    }

    public Veterinario registrarVeterinario(Veterinario veterinario) throws SQLException{

        Veterinario veterinarioBD;

        String sql = "INSERT INTO veterinarios(" +
                "nombre_veterinario," +
                "apellido_veterinario," +
                "tipo_documento_veterinario," +
                "numero_documento_veterinario," +
                "telefono_veterinario," +
                "matricula_veterinario," +
                "fecha_alta_veterinario)" +
                "VALUES(?,?,?,?,?,?,?) " +
                "RETURNING id_veterinario, activo_veterinario";

        try (Connection connection  = this.conexionBD.obtenerConexion(); PreparedStatement statement = connection.prepareStatement(sql)){
            statement.setString(1,veterinario.getNombre());
            statement.setString(2,veterinario.getApellido());
            statement.setString(3,veterinario.getTipoDocumento().getIdTipoDocumento());
            statement.setString(4,veterinario.getNumeroDocumento());
            statement.setString(5,veterinario.getTelefono());
            statement.setString(6,veterinario.getMatricula());
            statement.setObject(7,veterinario.getFechaAlta());

            try( ResultSet resultado = statement.executeQuery()){
                if ( resultado.next()){
                    int id = resultado.getInt("id_veterinario");
                    boolean activo = resultado.getBoolean("activo_veterinario");

                    veterinarioBD = new Veterinario(id,veterinario.getNombre(),veterinario.getApellido(),veterinario.getTipoDocumento(),veterinario.getNumeroDocumento(),veterinario.getTelefono(),veterinario.getFechaAlta(),veterinario.getMatricula(),activo);
                }else{
                    throw new SQLException("No se pudo obtener el veterinario registrado");
                }
            }
        }

        return veterinarioBD;
    }

    public boolean existenVeterinariosActivos() throws SQLException{
        try(Connection connection = this.conexionBD.obtenerConexion();PreparedStatement statement = connection.prepareStatement("SELECT EXISTS(SELECT 1 FROM veterinarios WHERE activo_veterinario = true)"); ResultSet resultSet = statement.executeQuery()){
            if (resultSet.next())
                return resultSet.getBoolean(1);
        }

        return false;
    }

    public void actualizarVeterinario(Veterinario veterinario) throws SQLException{
        String sql = "UPDATE veterinarios " +
                     "SET nombre_veterinario = ?, " +
                     "apellido_veterinario = ?, " +
                     "tipo_documento_veterinario = ?, " +
                     "numero_documento_veterinario = ?, " +
                     "telefono_veterinario = ?, " +
                     "matricula_veterinario = ? " +
                     "WHERE id_veterinario = ?";

        try(Connection connection = conexionBD.obtenerConexion(); PreparedStatement statement = connection.prepareStatement(sql)){
            statement.setString(1,veterinario.getNombre());
            statement.setString(2,veterinario.getApellido());
            statement.setString(3,veterinario.getTipoDocumento().getIdTipoDocumento());
            statement.setString(4,veterinario.getNumeroDocumento());
            statement.setString(5,veterinario.getTelefono());
            statement.setString(6,veterinario.getMatricula());
            statement.setInt(7,veterinario.getIdVeterinario());

            int resultado = statement.executeUpdate();

            if ( resultado != 1 )
                throw new SQLException("No se pudo actualizar el veterinario");
        }
    }
}
