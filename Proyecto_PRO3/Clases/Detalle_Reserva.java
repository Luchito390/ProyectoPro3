public class Detalle_Reserva {
	private int IDDetalle;
    private int cantidad;
    private double subtotal;
    private Tipo_Reserva tipoReserva; 

    public Detalle_Reserva(int cantidad, double subtotal, Tipo_Reserva tipoReserva) {
        this.cantidad = cantidad;
        this.subtotal = subtotal;
        this.tipoReserva = tipoReserva;
    }

	public int getIDDetalle() {
		return IDDetalle; 
	}
    public void setIDDetalle(int IDDetalle) {
		this.IDDetalle = IDDetalle; 
	}
	// --- //
    public int getCantidad() {
		return cantidad; 
	}
    public void setCantidad(int cantidad) {
		this.cantidad = cantidad; 
	}
	// --- //
    public double getSubtotal() { 
		return subtotal; 
	}
    public void setSubtotal(double subtotal) {
		this.subtotal = subtotal; 
	}
	// --- //
    public Tipo_Reserva getTipoReserva() {
		return tipoReserva; 
	}
    public void setTipoReserva(Tipo_Reserva tipoReserva) {
		this.tipoReserva = tipoReserva; 
	}
}