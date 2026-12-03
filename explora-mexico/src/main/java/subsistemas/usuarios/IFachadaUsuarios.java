/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package subsistemas.usuarios;

import dto.UsuarioDTO;

public interface IFachadaUsuarios {
    /** Inicio de sesión de estudiantes (rechaza cuentas de administrador). */
    UsuarioDTO iniciarSesion(String nombreUsuario, String contrasena);

    /** Inicio de sesión exclusivo para administradores (rechaza cuentas que no lo sean). */
    UsuarioDTO iniciarSesionAdministrador(String nombreUsuario, String contrasena);
    boolean registrarEstudiante(UsuarioDTO nuevoUsuario);
}