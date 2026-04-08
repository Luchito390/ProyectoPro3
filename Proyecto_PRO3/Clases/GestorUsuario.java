public class GestorUsuario implements IAutenticacion {

    @Override
    public boolean iniciarSesion(String correo, String contrasena) {
		//En proceso
        return false;
    }

    @Override
    public void cerrarSesion() {
	
	}

    @Override
    public void recuperarContrasena(String correo) {
		
	}
}