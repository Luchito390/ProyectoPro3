import java.util.Date;

public class Reporte {
    private int IDReporte;
    private Date fechaGeneracion;
    private String tipoReporte;
    private int totalRegistros;

    public Reporte(int IDReporte, Date fechaGeneracion, String tipoReporte, int totalRegistros) {
        this.IDReporte = IDReporte;
        this.fechaGeneracion = fechaGeneracion;
        this.tipoReporte = tipoReporte;
        this.totalRegistros = totalRegistros;
    }

    public int getIDReporte() { 
		return idReporte; 
	}
    public void setIDReporte(int idReporte) {
		this.idReporte = idReporte; 
	}
	// --- //
    public Date getFechaGeneracion() { 
		return fechaGeneracion; 
	}
    public void setFechaGeneracion(Date fechaGeneracion) { 
		this.fechaGeneracion = fechaGeneracion; 
	}
	// --- //	
    public String getTipoReporte() { 
		return tipoReporte; 
	}
    public void setTipoReporte(String tipoReporte) {
		this.tipoReporte = tipoReporte; 
	}
	// --- //
    public int getTotalRegistros() { 
		return totalRegistros; 
	}
    public void setTotalRegistros(int totalRegistros) {
		this.totalRegistros = totalRegistros; 
	}
}