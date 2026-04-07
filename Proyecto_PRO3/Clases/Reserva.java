import java.util.Date;
import java.util.List;
import java.util.ArrayList;

public class Reserva {
    private int IDReserva;
    private Date fechaRegistro;
    private Estado_Reserva estadoReserva;
    private int cantidadBoletos;
    private double montoTotal;
    private Date fechaUltimaModificacion;
    private String canalVenta;
    private Cliente cliente; 
    private ArrayList<Detalle_Reserva> detalles; 

    public Reserva(int IDReserva, Date fechaRegistro, Estado_Reserva estadoReserva, int cantidadBoletos, double montoTotal, Date fechaUltimaModificacion, String canalVenta, Cliente cliente, List<Detalle_Reserva> detalles) {
        this.IDReserva = IDReserva;
        this.fechaRegistro = fechaRegistro;
        this.estadoReserva = estadoReserva;
        this.cantidadBoletos = cantidadBoletos;
        this.montoTotal = montoTotal;
        this.fechaUltimaModificacion = fechaUltimaModificacion;
        this.canalVenta = canalVenta;
        this.cliente = cliente;
        this.detalles = new ArrayList<>();
    }
	// --- //
    public int getIDReserva() {
		return IDReserva; 
	}
    public void setIDReserva(int IDReserva) {
		this.IDReserva = IDReserva;
	}
	// --- //
    public Date getFechaRegistro() {return fechaRegistro; 
	}
    public void setFechaRegistro(Date fechaRegistro) {
		this.fechaRegistro = fechaRegistro; 
	}
	// --- //
    public Estado_Reserva getEstadoReserva() {
		return estadoReserva; 
	}
    public void setEstadoReserva(Estado_Reserva estadoReserva) {
		this.estadoReserva = estadoReserva;
	}
	// --- //
    public int getCantidadBoletos() {
		return cantidadBoletos; 
	}
    public void setCantidadBoletos(int cantidadBoletos) {
		this.cantidadBoletos = cantidadBoletos; 
	}
	// --- //
    public double getMontoTotal() {
		return montoTotal;
		}
    public void setMontoTotal(double montoTotal) {
		this.montoTotal = montoTotal; 
	}
	// --- //
    public Date getFechaUltimaModificacion() {
		return fechaUltimaModificacion;
	}
    public void setFechaUltimaModificacion(Date fechaUltimaModificacion) {
		this.fechaUltimaModificacion = fechaUltimaModificacion;
	}
	// --- //
    public String getCanalVenta() {
		return canalVenta; 
	}
    public void setCanalVenta(String canalVenta) {
		this.canalVenta = canalVenta; 
	}
	// --- //
    public Cliente getCliente() {
		return cliente;
	}
    public void setCliente(Cliente cliente) {
		this.cliente = cliente; 
	}
	// --- //
    public ArrayList<Detalle_Reserva> getDetalles() {
		return detalles; 
	}
    public void setDetalles(ArrayList<Detalle_Reserva> detalles) {
		this.detalles = detalles; 
	}
}