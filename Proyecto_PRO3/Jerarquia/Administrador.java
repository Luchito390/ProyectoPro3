import java.util.Date;

public class Administrador extends Usuario implements IGestionUsuarios, IConsulta {

    public Administrador(int IDUsuario, String nombres, String apellidos, Tipo_Documento tipoDocumento, String numeroDocumento, String correo, String contrasena) {
        super(IDUsuario, nombres, apellidos, tipoDocumento, numeroDocumento, correo, contrasena); 
    }
    //IGestionUsuarios
    @Override
    public void crearUsuario(Usuario u) { 
	
	}
    
    @Override
    public void editarUsuario(int ID) { 
	
	}
    
    @Override
    public void eliminarUsuario(int ID) { 
	
	}
   
    @Override
    public void bloquearUsuario(int ID) {	
	
	}

    //IConsulta
    @Override
    public Reporte generarReporte(Date fechaInicio, Date fechaFin) { 
        return new Reporte(); 
    }
    
    @Override
    public double calcularKPI(String tipoKPI) { 
        return 0.0; 
    }
    
    @Override
    public void exportarDashboard() { 
	
	}

    // --- // 
    public void configurarParametrosGlobales() { 
	
	}
    public void gestionarPermisos() { 
	
	}
}