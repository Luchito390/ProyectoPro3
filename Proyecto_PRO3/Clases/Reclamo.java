import java.util.Date;

public class Reclamo {
    private int IDReclamo;
    private Date fechaReclamo;
    private String descripcion;
    private Estado_Reclamo estadoReclamo;
    private String motivoResolucion;
    private Date fechaResolucion;
    private Reserva reserva; 

    public Reclamo(int IDReclamo, Date fechaReclamo, String descripcion, Estado_Reclamo estadoReclamo, String motivoResolucion, Date fechaResolucion, Reserva reserva) {
        this.IDReclamo = IDReclamo;
        this.fechaReclamo = fechaReclamo;
        this.descripcion = descripcion;
        this.estadoReclamo = estadoReclamo;
        this.motivoResolucion = motivoResolucion;
        this.fechaResolucion = fechaResolucion;
        this.reserva = reserva;
    }
	
	// --- //
    public int getIDReclamo() { 
		return IDReclamo; 
	}
    public void setIDReclamo(int IDReclamo) {
		this.IDReclamo = IDReclamo; 
	}
	// --- //
    public Date getFechaReclamo() {
		return fechaReclamo;
	}
    public void setFechaReclamo(Date fechaReclamo) { 
		this.fechaReclamo = fechaReclamo; 
	}
	// --- //
    public String getDescripcion() {
		return descripcion;
	}
    public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}
	// --- //
    public Estado_Reclamo getEstadoReclamo() {
		return estadoReclamo; 
	}
    public void setEstadoReclamo(Estado_Reclamo estadoReclamo) {
		this.estadoReclamo = estadoReclamo; 
	}
	// --- //
    public String getMotivoResolucion() {
		return motivoResolucion; 
	}
    public void setMotivoResolucion(String motivoResolucion) {
		this.motivoResolucion = motivoResolucion;
	}
	// --- //
    public Date getFechaResolucion() {
		return fechaResolucion; 
	}
    public void setFechaResolucion(Date fechaResolucion) {
		this.fechaResolucion = fechaResolucion; 
	}
	// --- //
    public Reserva getReserva() {
		return reserva; 
	}
    public void setReserva(Reserva reserva) {
		this.reserva = reserva;
	}
}