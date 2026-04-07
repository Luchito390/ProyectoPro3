public class Usuario {
    protected int IDUsuario;
    protected String nombres;
    protected String apellidos;
    protected Tipo_Documento tipoDocumento;
    protected String numeroDocumento;
    protected String correo;
    protected String contrasena;

    public Usuario(int IDUsuario, String nombres, String apellidos, Tipo_Documento tipoDocumento, String numeroDocumento, String correo, String contrasena) {
        this.IDUsuario = IDUsuario;
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.tipoDocumento = tipoDocumento;
        this.numeroDocumento = numeroDocumento;
        this.correo = correo;
        this.contrasena = contrasena;
    }
	
	// --- //
    public int getIDUsuario() { 
		return IDUsuario; 
	}
    public void setIDUsuario(int IDUsuario) { 
		this.IDUsuario = IDUsuario; 
	}
	// --- //
    public String getNombres() {
		return nombres; 
	}
    public void setNombres(String nombres) {
		this.nombres = nombres; 
	}
	// --- //
    public String getApellidos() {
		return apellidos; 
	}
    public void setApellidos(String apellidos) {
		this.apellidos = apellidos; 
	}
	// --- //
    public Tipo_Documento getTipoDocumento() {
		return tipoDocumento; 
	}
    public void setTipoDocumento(Tipo_Documento tipoDocumento) {
		this.tipoDocumento = tipoDocumento; 
	}
	// --- //
    public String getNumeroDocumento() {
		return numeroDocumento; 
	}
    public void setNumeroDocumento(String numeroDocumento) {
		this.numeroDocumento = numeroDocumento;
	}
	// --- //
    public String getCorreo() {
		return correo; 
	}
    public void setCorreo(String correo) {
		this.correo = correo; 
	}
	// --- //
    public String getContrasena() {
		return contrasena; 
	}
    public void setContrasena(String contrasena) {
		this.contrasena = contrasena; 
	}
}