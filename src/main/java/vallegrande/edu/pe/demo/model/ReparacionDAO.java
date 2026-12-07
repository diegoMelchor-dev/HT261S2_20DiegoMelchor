package vallegrande.edu.pe.demo.model;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

/**
 * Acceso a datos de la tabla reparacion (CRUD con eliminado lógico).
 */
public class ReparacionDAO {

    // READ: solo registros activos
    public List<Reparacion> listar() throws SQLException {
        String sql = "SELECT r.codigo_reparacion, r.dni_cliente, r.nombre_cliente, "
                + "r.id_tipo, t.nombre AS tipo, r.marca, r.modelo, r.fecha_recepcion, "
                + "r.id_tecnico, tc.nombre AS tecnico, r.problema_reportado, "
                + "r.diagnostico_tecnico, r.estado_reparacion, r.costo, r.en_garantia "
                + "FROM reparacion r "
                + "JOIN tipo_dispositivo t ON r.id_tipo = t.id_tipo "
                + "JOIN tecnico tc ON r.id_tecnico = tc.id_tecnico "
                + "WHERE r.activo = 1 ORDER BY r.codigo_reparacion";

        List<Reparacion> lista = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Reparacion r = new Reparacion();
                r.setCodigo(rs.getInt("codigo_reparacion"));
                r.setDni(rs.getString("dni_cliente"));
                r.setNombre(rs.getString("nombre_cliente"));
                r.setIdTipo(rs.getInt("id_tipo"));
                r.setTipo(rs.getString("tipo"));
                r.setMarca(rs.getString("marca"));
                r.setModelo(rs.getString("modelo"));
                r.setFecha(rs.getDate("fecha_recepcion").toLocalDate());
                r.setIdTecnico(rs.getInt("id_tecnico"));
                r.setTecnico(rs.getString("tecnico"));
                r.setProblema(rs.getString("problema_reportado"));
                r.setDiagnostico(rs.getString("diagnostico_tecnico"));
                r.setEstado(rs.getString("estado_reparacion"));
                r.setCosto(rs.getDouble("costo"));
                r.setGarantia(rs.getInt("en_garantia") == 1);
                lista.add(r);
            }
        }
        return lista;
    }

    // CREATE
    public void insertar(Reparacion r) throws SQLException {
        String sql = "INSERT INTO reparacion (dni_cliente, nombre_cliente, id_tipo, marca, "
                + "modelo, fecha_recepcion, id_tecnico, problema_reportado, "
                + "diagnostico_tecnico, estado_reparacion, costo, en_garantia) "
                + "VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            llenar(ps, r);
            ps.executeUpdate();
        }
    }

    // UPDATE
    public void actualizar(Reparacion r) throws SQLException {
        String sql = "UPDATE reparacion SET dni_cliente=?, nombre_cliente=?, id_tipo=?, marca=?, "
                + "modelo=?, fecha_recepcion=?, id_tecnico=?, problema_reportado=?, "
                + "diagnostico_tecnico=?, estado_reparacion=?, costo=?, en_garantia=? "
                + "WHERE codigo_reparacion=?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            llenar(ps, r);
            ps.setInt(13, r.getCodigo());
            ps.executeUpdate();
        }
    }

    // DELETE lógico: no borra la fila, solo la marca como inactiva
    public void eliminarLogico(int codigo) throws SQLException {
        String sql = "UPDATE reparacion SET activo = 0 WHERE codigo_reparacion = ?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, codigo);
            ps.executeUpdate();
        }
    }

    public List<Opcion> listarTipos() throws SQLException {
        return listarOpciones("SELECT id_tipo, nombre FROM tipo_dispositivo ORDER BY nombre");
    }

    public List<Opcion> listarTecnicos() throws SQLException {
        return listarOpciones("SELECT id_tecnico, nombre FROM tecnico ORDER BY nombre");
    }

    private List<Opcion> listarOpciones(String sql) throws SQLException {
        List<Opcion> lista = new ArrayList<>();
        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                lista.add(new Opcion(rs.getInt(1), rs.getString(2)));
            }
        }
        return lista;
    }

    private void llenar(PreparedStatement ps, Reparacion r) throws SQLException {
        ps.setString(1, r.getDni());
        ps.setString(2, r.getNombre());
        ps.setInt(3, r.getIdTipo());
        ps.setString(4, r.getMarca());
        ps.setString(5, r.getModelo());
        ps.setDate(6, Date.valueOf(r.getFecha()));
        ps.setInt(7, r.getIdTecnico());
        ps.setString(8, r.getProblema());
        if (r.getDiagnostico() == null || r.getDiagnostico().isBlank()) {
            ps.setNull(9, Types.VARCHAR);
        } else {
            ps.setString(9, r.getDiagnostico());
        }
        ps.setString(10, r.getEstado());
        ps.setDouble(11, r.getCosto());
        ps.setInt(12, r.isGarantia() ? 1 : 0);
    }
}