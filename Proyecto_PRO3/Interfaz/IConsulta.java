import.java.util.Date;

public interface IConsulta{
	Reporte generarReporte(Date fechaInicio, Date fechaFin);		
    double calcularKPI(String tipoKPI);
    void exportarDashboard()
}	