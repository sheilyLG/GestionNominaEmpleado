public class EmpleadoTiempoCompleto extends Empleado {

    private double bonoPrestaciones;

    public EmpleadoTiempoCompleto(String cedula, String nombre, double salarioBase, double bonoPrestaciones) {
        super(cedula, nombre, salarioBase);
        this.bonoPrestaciones = bonoPrestaciones;
    }

    public double getBonoPrestaciones() {
        return bonoPrestaciones;
    }

    public void setBonoPrestaciones(double bonoPrestaciones) {
        this.bonoPrestaciones = bonoPrestaciones;
    }

    @Override
    public double calcularSalarioNeto() {
        double saludYPension = getSalarioBase() * 0.08;
        return getSalarioBase() + bonoPrestaciones - saludYPension;
    }

    @Override
    public String getTipo() {
        return "Tiempo Completo";
    }
}