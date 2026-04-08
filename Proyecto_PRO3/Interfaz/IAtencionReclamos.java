public interface IAtencionReclamos{
	void atenderReclamo(int IDReclamo);
    void evaluarProcedencia(int IDReclamo, boolean procede);
}