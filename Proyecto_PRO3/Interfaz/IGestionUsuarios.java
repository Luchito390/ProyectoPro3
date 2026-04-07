public interface IGestionUsuarios{
	void crearUsuario(Usuario U);
	void editarUsuario(int ID);
	void eliminarUsuario(int ID);
	void bloquearUsuario(int ID);
}