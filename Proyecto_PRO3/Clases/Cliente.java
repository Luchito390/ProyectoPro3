import.java.util.Date;

public class Cliente {
    private String nombres;
    private String apellidos;
    private Tipo_Documento tipoDocumento;
    private String numeroDocumento;
    private String nacionalidad;
    private String correo;
	private Date fechaRegistro;

    public Cliente(String nombres, String apellidos, Tipo_Documento tipoDocumento, String numeroDocumento, String nacionalidad, String correo, Date fechaRegistro) {
        this.nombres = nombres;
        this.apellidos = apellidos;
        this.tipoDocumento = tipoDocumento;
        this.numeroDocumento = numeroDocumento;
        this.nacionalidad = nacionalidad;
        this.correo = correo;
		this.fechaRegistro = fechaRegistro;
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
    public String getNacionalidad() {
		return nacionalidad; 
	}
    public void setNacionalidad(String nacionalidad) { 
		this.nacionalidad = nacionalidad;
	}
	// --- //
    public String getCorreo() { 
		return correo; 
	}
    public void setCorreo(String correo) { 
		this.correo = correo; 
	}
	// --- //
	public Date getFechaRegistro() {
		return fechaRegistro; 
	}
    public void setFechaRegistro(Date fechaRegistro) {
		this.fechaRegistro = fechaRegistro;
	}
}