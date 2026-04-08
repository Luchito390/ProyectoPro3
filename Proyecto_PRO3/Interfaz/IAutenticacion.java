public interface IAutenticacion {
    boolean iniciarSesion(String correo, String contrasena);
    void cerrarSesion();
    void recuperarContrasena(String correo);
}