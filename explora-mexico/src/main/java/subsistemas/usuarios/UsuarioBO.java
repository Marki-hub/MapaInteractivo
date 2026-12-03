/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package subsistemas.usuarios;

import dao.UsuarioDAO;
import dao.mongo.UsuarioDAOImpl;
import dto.UsuarioDTO;
import model.Estudiante;
import model.Usuario;

class UsuarioBO {

    private final UsuarioDAO usuarioDAO;

    UsuarioBO() {
        this.usuarioDAO = new UsuarioDAOImpl();
    }

    /** Rol que tiene permiso de editar información, experiencias, ONGs y quizzes. */
    private static final String ROL_ADMIN = "ADMIN";

    /** Usuario y contraseña del administrador de prueba (se crea solo si no existe). */
    private static final String ADMIN_PRUEBA_USUARIO = "admin";
    private static final String ADMIN_PRUEBA_CONTRASENA = "admin";

    /**
     * Valida el login de un estudiante. Una cuenta de administrador no entra por
     * aquí: debe usar {@link #validarLoginAdministrador(String, String)}.
     */
    UsuarioDTO validarLogin(String nombreUsuario, String contrasena) {
        UsuarioDTO dto = consultarCredenciales(nombreUsuario, contrasena);
        if (dto != null && ROL_ADMIN.equalsIgnoreCase(dto.getRolUsuario())) {
            return null;
        }
        return dto;
    }

    /**
     * Valida el login del administrador. Devuelve null si las credenciales son
     * incorrectas o la cuenta no tiene rol ADMIN.
     */
    UsuarioDTO validarLoginAdministrador(String nombreUsuario, String contrasena) {
        UsuarioDTO dto = consultarCredenciales(nombreUsuario, contrasena);
        if (dto != null && ROL_ADMIN.equalsIgnoreCase(dto.getRolUsuario())) {
            return dto;
        }
        return null;
    }

    /**
     * Crea el administrador de prueba (admin / admin) si todavía no existe en la
     * base de datos. Se llama justo antes de validar un login.
     */
    private void asegurarAdministradorDePrueba() {
        if (usuarioDAO.buscarPorNombre(ADMIN_PRUEBA_USUARIO) == null) {
            Usuario admin = new Usuario();
            admin.setNombreUsuario(ADMIN_PRUEBA_USUARIO);
            admin.setCorreo("admin@explora.mx");
            admin.setContrasena(ADMIN_PRUEBA_CONTRASENA);
            admin.setRolUsuario(ROL_ADMIN);
            usuarioDAO.guardar(admin);
        }
    }

    private UsuarioDTO consultarCredenciales(String nombreUsuario, String contrasena) {
        if (nombreUsuario == null || nombreUsuario.isBlank() || contrasena == null || contrasena.isBlank()) {
            return null;
        }
        asegurarAdministradorDePrueba();
        Usuario entidad = usuarioDAO.buscarPorCredenciales(nombreUsuario, contrasena);
        if (entidad == null) {
            return null;
        }
        UsuarioDTO dto = new UsuarioDTO();
        dto.setIdUsuario(entidad.getIdUsuario().toHexString());
        dto.setNombreUsuario(entidad.getNombreUsuario());
        dto.setCorreo(entidad.getCorreo());
        dto.setRolUsuario(entidad.getRolUsuario());
        if (entidad instanceof Estudiante est) {
            dto.setPuntuacionQuizzes(est.getPuntuacionQuizzes());
        }
        return dto;
    }

    boolean registrarEstudiante(UsuarioDTO dto) {
        if (dto == null || dto.getNombreUsuario() == null || dto.getNombreUsuario().isBlank()
                || dto.getCorreo() == null || dto.getContrasena() == null) {
            return false;
        }
        if (usuarioDAO.buscarPorNombre(dto.getNombreUsuario()) != null) {
            return false;
        }
        Estudiante nuevo = new Estudiante();
        nuevo.setNombreUsuario(dto.getNombreUsuario());
        nuevo.setCorreo(dto.getCorreo());
        nuevo.setContrasena(dto.getContrasena());
        nuevo.setRolUsuario("CLIENTE");
        nuevo.setPuntuacionQuizzes(0.0);
        usuarioDAO.guardar(nuevo);
        return true;
    }
}