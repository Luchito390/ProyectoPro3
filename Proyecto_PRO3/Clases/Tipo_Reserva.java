public class Tipo_Reserva {
    private int IDTipoR;
    private String descripcion;
    private double precio;

    public Tipo_Reserva(int IDTipoR, String descripcion, double precio) {
        this.IDTipoR = IDTipoR;
        this.descripcion = descripcion;
        this.precio = precio;
    }

    public int getIDTipoR() {
		return IDTipoR;
	}
    public void setIDTipoR(int IDTipoR) {
		this.IDTipoR = IDTipoR; 
	}
	// --- //
    public String getDescripcion() {
		return descripcion; 
	}
    public void setDescripcion(String descripcion) { 
		this.descripcion = descripcion; 
	}
	// --- //
    public double getPrecio() { 
		return precio; 
	}
    public void setPrecio(double precio) {
		this.precio = precio; 
	}
}