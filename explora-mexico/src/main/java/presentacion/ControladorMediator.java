/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package presentacion;


import dto.EstadoDTO;
import dto.ExperienciaDTO;
import dto.ONGDTO;
import dto.QuizDTO;
import dto.UsuarioDTO;
import java.util.List;
import javax.swing.JFrame;
import subsistemas.estados.FachadaEstados;
import subsistemas.estados.IFachadaEstados;
import subsistemas.quizzes.FachadaQuizzes;
import subsistemas.quizzes.IFachadaQuizzes;
import subsistemas.usuarios.FachadaUsuarios;
import subsistemas.usuarios.IFachadaUsuarios;

public class ControladorMediator {

    private static ControladorMediator instancia;

    private final IFachadaUsuarios fachadaUsuarios;
    private final IFachadaEstados fachadaEstados;
    private final IFachadaQuizzes fachadaQuizzes;

    private UsuarioDTO usuarioActual;
    private EstadoDTO estadoActual;
    private JFrame ventanaActual;

    private ControladorMediator() {
        this.fachadaUsuarios = new FachadaUsuarios();
        this.fachadaEstados = new FachadaEstados();
        this.fachadaQuizzes = new FachadaQuizzes();
    }

    public static ControladorMediator getInstancia() {
        if (instancia == null) {
            instancia = new ControladorMediator();
        }
        return instancia;
    }

    public void mostrarVentana(JFrame nuevaVentana) {
        if (ventanaActual != null) {
            ventanaActual.dispose();
        }
        ventanaActual = nuevaVentana;
        ventanaActual.setLocationRelativeTo(null);
        ventanaActual.setVisible(true);
    }


    public boolean iniciarSesion(String nombreUsuario, String contrasena) {
        UsuarioDTO usuario = fachadaUsuarios.iniciarSesion(nombreUsuario, contrasena);
        if (usuario != null) {
            this.usuarioActual = usuario;
            return true;
        }
        return false;
    }

    /**
     * Inicio de sesión exclusivo de administrador (botón "Iniciar como
     * administrador" de FrmInicio).
     *
     * @return true si las credenciales son de un usuario con rol ADMIN
     */
    public boolean iniciarSesionAdministrador(String nombreUsuario, String contrasena) {
        UsuarioDTO usuario = fachadaUsuarios.iniciarSesionAdministrador(nombreUsuario, contrasena);
        if (usuario != null) {
            this.usuarioActual = usuario;
            return true;
        }
        return false;
    }

    public void iniciarComoInvitado() {
        UsuarioDTO invitado = new UsuarioDTO();
        invitado.setNombreUsuario("Invitado");
        invitado.setRolUsuario("INVITADO");
        invitado.setPuntuacionQuizzes(0.0);
        this.usuarioActual = invitado;
    }

    public boolean registrarEstudiante(String nombreUsuario, String correo, String contrasena) {
        UsuarioDTO nuevo = new UsuarioDTO();
        nuevo.setNombreUsuario(nombreUsuario);
        nuevo.setCorreo(correo);
        nuevo.setContrasena(contrasena);
        nuevo.setRolUsuario("CLIENTE");
        return fachadaUsuarios.registrarEstudiante(nuevo);
    }

    public boolean esAdministrador() {
        return usuarioActual != null && "ADMIN".equalsIgnoreCase(usuarioActual.getRolUsuario());
    }

    /**
     * Candado de permisos: las operaciones de edición (experiencias, ONGs y
     * quizzes) solo las puede hacer el administrador.
     */
    private void exigirAdministrador() {
        if (!esAdministrador()) {
            throw new SecurityException("Solo el administrador puede realizar esta acción.");
        }
    }

    // --- FLUJO DE ESTADOS, EXPERIENCIAS, ONGs Y CONABIO ---

    public EstadoDTO seleccionarEstado(String nombreEstado) {
        this.estadoActual = fachadaEstados.obtenerEstadoPorNombre(nombreEstado);
        return this.estadoActual;
    }

    public List<EstadoDTO> obtenerTodosLosEstados() {
        return fachadaEstados.obtenerTodosLosEstados();
    }

    public void agregarExperiencia(String nombreEstado, ExperienciaDTO expDTO) {
        exigirAdministrador();
        fachadaEstados.agregarExperiencia(nombreEstado, expDTO);
        if (estadoActual != null && estadoActual.getNombreEstado().equalsIgnoreCase(nombreEstado)) {
            this.estadoActual = fachadaEstados.obtenerEstadoPorNombre(nombreEstado);
        }
    }

    public void eliminarExperiencia(String nombreEstado, int indice) {
        exigirAdministrador();
        fachadaEstados.eliminarExperiencia(nombreEstado, indice);
        if (estadoActual != null && estadoActual.getNombreEstado().equalsIgnoreCase(nombreEstado)) {
            this.estadoActual = fachadaEstados.obtenerEstadoPorNombre(nombreEstado);
        }
    }

    public void agregarONG(String nombreEstado, ONGDTO ongDTO) {
        exigirAdministrador();
        fachadaEstados.agregarONG(nombreEstado, ongDTO);
        if (estadoActual != null && estadoActual.getNombreEstado().equalsIgnoreCase(nombreEstado)) {
            this.estadoActual = fachadaEstados.obtenerEstadoPorNombre(nombreEstado);
        }
    }

    public String consultarFichaExternaCONABIO(Long idEspecie) {
        return fachadaEstados.consultarFichaExternaCONABIO(idEspecie);
    }


    public void registrarQuizEnEstado(String nombreEstado, QuizDTO quizDTO) {
        exigirAdministrador();
        fachadaQuizzes.registrarQuizEnEstado(nombreEstado, quizDTO);
        if (estadoActual != null && estadoActual.getNombreEstado().equalsIgnoreCase(nombreEstado)) {
            this.estadoActual = fachadaEstados.obtenerEstadoPorNombre(nombreEstado);
        }
    }

    /**
     * Elimina un quiz de una región (solo administrador).
     *
     * @param nombreEstado región a la que pertenece el quiz
     * @param idQuiz       id del quiz (QuizDTO.getIdQuiz())
     */
    public void eliminarQuiz(String nombreEstado, String idQuiz) {
        exigirAdministrador();
        fachadaQuizzes.eliminarQuiz(nombreEstado, idQuiz);
        if (estadoActual != null && estadoActual.getNombreEstado().equalsIgnoreCase(nombreEstado)) {
            this.estadoActual = fachadaEstados.obtenerEstadoPorNombre(nombreEstado);
        }
    }

    public List<QuizDTO> obtenerQuizzesPorEstado(String nombreEstado) {
        return fachadaQuizzes.obtenerQuizzesPorEstado(nombreEstado);
    }

    public double evaluarQuiz(QuizDTO quizRespondido) {
        return fachadaQuizzes.evaluarYGuardarPuntaje(quizRespondido, usuarioActual);
    }


    public UsuarioDTO getUsuarioActual() {
        return usuarioActual;
    }

    public EstadoDTO getEstadoActual() {
        return estadoActual;
    }
}
