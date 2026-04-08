import java.util.Date;

public class Analista extends Usuario implements IConsulta {

    public Analista(int IDUsuario, String nombres, String apellidos, Tipo_Documento tipoDocumento, String numeroDocumento, String correo, String contrasena) {
        super(IDUsuario, nombres, apellidos, tipoDocumento, numeroDocumento, correo, contrasena);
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
}