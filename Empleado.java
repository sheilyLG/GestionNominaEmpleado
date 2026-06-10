
public abstract class Empleado {
    // Atributos privados (Encapsulamiento)
    private String cedula;
    private String nombre;
    private double salarioBase;

    // Constructor de la superclase
    public Empleado(String cedula, String nombre, double salarioBase) {
        this.cedula = cedula;
        this.nombre = nombre;
        this.salarioBase = salarioBase;
    }

    // Métodos Getter y Setter
    public String getCedula() { return cedula; }
    public void setCedula(String cedula) { this.cedula = cedula; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public double getSalarioBase() { return salarioBase; }
    public void setSalarioBase(double salarioBase) { this.salarioBase = salarioBase; }

    // Método abstracto que obliga a las clases hijas a implementar el Polimorfismo
    public abstract double calcularSalarioNeto();

    // Método común que será heredado
    public String getTipo() {
        return "General";
    }
}