package controlador;

import bd.Conexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import modelo.VideoJuego;

public class GestorVideoJuego {

    // CREATE
    public boolean insertar(VideoJuego juego) {
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = new Conexion().obtenerConexion();

            // Obtener id_compania, creando la compañía si no existe
            int idCompania = obtenerOCrearCompania(conn, juego.getCompania());

            String sql = "INSERT INTO video_juego (titulo, genero, plataforma, fecha_lanzamiento, precio, id_compania) VALUES (?, ?, ?, ?, ?, ?)";
            ps = conn.prepareStatement(sql);

            ps.setString(1, juego.getTitulo());
            ps.setString(2, juego.getGenero());
            ps.setString(3, juego.getPlataforma());

            if (juego.getFechaLanzamiento() != null) {
                ps.setDate(4, Date.valueOf(juego.getFechaLanzamiento()));
            } else {
                ps.setDate(4, null);
            }

            ps.setInt(5, juego.getPrecio());
            ps.setInt(6, idCompania);

            int filas = ps.executeUpdate();
            return filas > 0;

        } catch (SQLException e) {
            System.out.println("Error insertar: " + e.getMessage());
            return false;
        } finally {
            cerrar(ps, conn, null);
        }
    }

    // READ - listar todos (JOIN para mostrar nombre de compañía)
    public List<VideoJuego> listar() {
        List<VideoJuego> lista = new ArrayList<>();
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        try {
            conn = new Conexion().obtenerConexion();
            String sql = "SELECT v.id_video_juego, v.titulo, v.genero, v.plataforma, v.fecha_lanzamiento, v.precio, c.nombre AS compania " +
                         "FROM video_juego v " +
                         "JOIN compania_desarrolladora c ON v.id_compania = c.id_compania";
            ps = conn.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                VideoJuego juego = new VideoJuego(
                    rs.getInt("id_video_juego"),
                    rs.getString("titulo"),
                    rs.getString("genero"),
                    rs.getString("plataforma"),
                    (rs.getDate("fecha_lanzamiento") != null) ? rs.getDate("fecha_lanzamiento").toLocalDate() : null,
                    rs.getInt("precio"),
                    rs.getString("compania")
                );
                lista.add(juego);
            }
        } catch (SQLException e) {
            System.out.println("Error listar: " + e.getMessage());
        } finally {
            cerrar(ps, conn, rs);
        }
        return lista;
    }

    // READ - buscar por ID (JOIN)
    public VideoJuego buscarPorId(int id) {
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        VideoJuego juego = null;
        try {
            conn = new Conexion().obtenerConexion();
            String sql = "SELECT v.id_video_juego, v.titulo, v.genero, v.plataforma, v.fecha_lanzamiento, v.precio, c.nombre AS compania " +
                         "FROM video_juego v " +
                         "JOIN compania_desarrolladora c ON v.id_compania = c.id_compania " +
                         "WHERE v.id_video_juego = ?";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            rs = ps.executeQuery();

            if (rs.next()) {
                juego = new VideoJuego(
                    rs.getInt("id_video_juego"),
                    rs.getString("titulo"),
                    rs.getString("genero"),
                    rs.getString("plataforma"),
                    (rs.getDate("fecha_lanzamiento") != null) ? rs.getDate("fecha_lanzamiento").toLocalDate() : null,
                    rs.getInt("precio"),
                    rs.getString("compania")
                );
            }
        } catch (SQLException e) {
            System.out.println("Error buscarPorId: " + e.getMessage());
        } finally {
            cerrar(ps, conn, rs);
        }
        return juego;
    }

    // UPDATE
    public boolean actualizar(VideoJuego juego) {
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = new Conexion().obtenerConexion();

            // Obtener id_compania, creando si no existe
            int idCompania = obtenerOCrearCompania(conn, juego.getCompania());

            String sql = "UPDATE video_juego SET titulo=?, genero=?, plataforma=?, fecha_lanzamiento=?, precio=?, id_compania=? WHERE id_video_juego=?";
            ps = conn.prepareStatement(sql);

            ps.setString(1, juego.getTitulo());
            ps.setString(2, juego.getGenero());
            ps.setString(3, juego.getPlataforma());

            if (juego.getFechaLanzamiento() != null) {
                ps.setDate(4, Date.valueOf(juego.getFechaLanzamiento()));
            } else {
                ps.setDate(4, null);
            }

            ps.setInt(5, juego.getPrecio());
            ps.setInt(6, idCompania);
            ps.setInt(7, juego.getIdVideoJuego());

            int filas = ps.executeUpdate();
            return filas > 0;

        } catch (SQLException e) {
            System.out.println("Error actualizar: " + e.getMessage());
            return false;
        } finally {
            cerrar(ps, conn, null);
        }
    }

    // DELETE
    public boolean eliminar(int id) {
        Connection conn = null;
        PreparedStatement ps = null;
        try {
            conn = new Conexion().obtenerConexion();
            String sql = "DELETE FROM video_juego WHERE id_video_juego=?";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, id);

            int filas = ps.executeUpdate();
            return filas > 0;

        } catch (SQLException e) {
            System.out.println("Error eliminar: " + e.getMessage());
            return false;
        } finally {
            cerrar(ps, conn, null);
        }
    }

    // Método auxiliar: obtener o crear compañía
    private int obtenerOCrearCompania(Connection conn, String nombreCompania) throws SQLException {
        PreparedStatement ps = null;
        ResultSet rs = null;
        int idCompania = 0;
        try {
            // Buscar compañía
            String sql = "SELECT id_compania FROM compania_desarrolladora WHERE nombre = ?";
            ps = conn.prepareStatement(sql);
            ps.setString(1, nombreCompania);
            rs = ps.executeQuery();
            if (rs.next()) {
                idCompania = rs.getInt("id_compania");
            } else {
                // Crear compañía si no existe
                rs.close();
                ps.close();
                String insertSql = "INSERT INTO compania_desarrolladora (nombre, pais) VALUES (?, ?)";
                ps = conn.prepareStatement(insertSql, Statement.RETURN_GENERATED_KEYS);
                ps.setString(1, nombreCompania);
                ps.setString(2, null); // país opcional
                ps.executeUpdate();
                ResultSet generatedKeys = ps.getGeneratedKeys();
                if (generatedKeys.next()) {
                    idCompania = generatedKeys.getInt(1);
                }
                generatedKeys.close();
            }
        } finally {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
        }
        return idCompania;
    }

    // Método utilitario para cerrar recursos
    private void cerrar(PreparedStatement ps, Connection conn, ResultSet rs) {
        try { if (rs != null) rs.close(); } catch (SQLException ignored) {}
        try { if (ps != null) ps.close(); } catch (SQLException ignored) {}
        try { if (conn != null) conn.close(); } catch (SQLException ignored) {}
    }
}