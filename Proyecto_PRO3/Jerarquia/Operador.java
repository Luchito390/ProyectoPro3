public class Operador extends Usuario implements IGestionReservas, IAtencionReclamos {

    public Operador(int IDUsuario, String nombres, String apellidos, Tipo_Documento tipoDocumento, String numeroDocumento, String correo, String contrasena) {
        super(IDUsuario, nombres, apellidos, tipoDocumento, numeroDocumento, correo, contrasena);
    }

    //IGestionReservas
    @Override
    public void modificarReserva(int idReserva) { 
	
	}
    
    @Override
    public void anularReserva(int idReserva) { 
	
	}

    //IAtencionReclamos
    @Override
    public void atenderReclamo(int idReclamo) { 
	
	}
    
    @Override
    public void evaluarProcedencia(int idReclamo, boolean procede) { 
	
	}
}