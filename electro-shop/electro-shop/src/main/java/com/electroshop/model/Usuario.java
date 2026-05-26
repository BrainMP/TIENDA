package com.electroshop.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class Usuario {

    private int id;
    private String nombre;
    private String correo;
    private String contrasena;

    private JdbcTemplate jdbcTemplate;

    public Usuario() {
    }

    @Autowired
    public Usuario(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public Usuario(int id, String nombre, String correo, String contrasena) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.contrasena = contrasena;
    }
    // Iniciar sesion
    public Usuario validarLogin(String correo, String contrasena) {
        String sql = "CALL sp_gestionar_usuario(?, ?, ?, ?, ?)";

        List<Usuario> usuarios = jdbcTemplate.query(
                sql,
                (rs, rowNum) -> new Usuario(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("correo"),
                        rs.getString("contrasena")
                ),
                "LOGIN",
                null,
                null,
                correo,
                contrasena
        );

        if (usuarios.isEmpty()) {
            return null;
        }

        return usuarios.get(0);
    }

    // Registrar usuario
    public void registrarUsuario(Usuario usuario) {
        String sql = "CALL sp_gestionar_usuario(?, ?, ?, ?, ?)";

        jdbcTemplate.update(
                sql,
                "INSERTAR",
                null,
                usuario.getNombre(),
                usuario.getCorreo(),
                usuario.getContrasena()
        );
    }

    // Listar usuarios
    public List<Usuario> listarUsuarios() {
        String sql = "CALL sp_gestionar_usuario(?, ?, ?, ?, ?)";

        return jdbcTemplate.query(
                sql,
                (rs, rowNum) -> new Usuario(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("correo"),
                        rs.getString("contrasena")
                ),
                "LISTAR",
                null,
                null,
                null,
                null
        );
    }

    // Eliminar usuario
    public void eliminarUsuario(int id) {
        String sql = "CALL sp_gestionar_usuario(?, ?, ?, ?, ?)";

        jdbcTemplate.update(
                sql,
                "ELIMINAR",
                id,
                null,
                null,
                null
        );
    }

    public Usuario buscarPorId(int id) {
        return listarUsuarios()
                .stream()
                .filter(usuario -> usuario.getId() == id)
                .findFirst()
                .orElse(null);
    }

    // Actualizar usuario
    public void actualizarUsuario(Usuario usuario) {
        String sql = "CALL sp_gestionar_usuario(?, ?, ?, ?, ?)";

        jdbcTemplate.update(
                sql,
                "ACTUALIZAR",
                usuario.getId(),
                usuario.getNombre(),
                usuario.getCorreo(),
                usuario.getContrasena()
        );
    }

    // GETTERS Y SETTERS
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }


    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }


    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }


    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }
}