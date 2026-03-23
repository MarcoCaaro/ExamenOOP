package ExamenOOP;

/**
 * Esta clase representa a un empleado de la empresa.
 */

public class Empleado {

    private String dniEmpleado;
    private String nombre;
    private double salarioBase;
    private double porcentajeBonificacion;
    private int horasExtra;
//Static ya que es un atributo compartido por todos los empleados
    private static double precioHoraExtra = 0.0;

    /**
     * Metodo constructor de empleado
     */
    public Empleado(String dniEmpleado, String nombre, double salarioBase, double porcentajeBonificacion) {

        this.dniEmpleado = dniEmpleado;
        this.nombre = nombre;
        this.salarioBase = salarioBase;
        this.porcentajeBonificacion = porcentajeBonificacion;
        this.horasExtra = 0;
    }

    // Los getters y setters
    
    public String getDniEmpleado() {
        return dniEmpleado;
    }

    public double getPorcentajeBonificacion() {
        return porcentajeBonificacion;
    }

    public int getHorasExtra() {
        return horasExtra;
    }

    public void setHorasExtra(int horasExtra) {
    	
        if (horasExtra >= 0) {
            this.horasExtra = horasExtra;
        }
        
    }

    public void setPorcentajeBonificacion(double porcentajeBonificacion) {
    	
        if (porcentajeBonificacion >= 0 && porcentajeBonificacion <= 30) {
            this.porcentajeBonificacion = porcentajeBonificacion;
        
        }
    }

    public static void setPrecioHoraExtra(double nuevoPrecio) {
    	
        if (nuevoPrecio >= 0) {
            precioHoraExtra = nuevoPrecio;
        
        }
    }

    /**
     * Calculo del porcentaje de bonificación del empleado
     */
    public double calcularBonificacion() {
        return salarioBase * (porcentajeBonificacion / 100.0);
    }

    /**
     * Calculo de las horas extra
     */
    public double calcularHorasExtra() {
        return horasExtra * precioHoraExtra;
    }

    /**
     * Calculo del salario total del empleado.
     */
    public double calcularSalarioTotal() {
        return salarioBase + calcularBonificacion() + calcularHorasExtra();
    }

    /**
     * Indicacion para ver si el empleado tiene alto desempeño
     */
    public boolean indicarAltoDesempeño() {
        return porcentajeBonificacion > 15;
    }

    /**
     * Dos empleados son iguales si tienen el mismo dni
     */
    
    @Override
    public boolean equals(Object obj) {
        if (obj instanceof Empleado) {
            Empleado otro = (Empleado) obj;
            return this.dniEmpleado.equalsIgnoreCase(otro.dniEmpleado);
        }
        return false;
    }

    /**
     * Tabla de representación de los datos del empleado
     */
    @Override
    public String toString() {
        return dniEmpleado + " - " + nombre + "\nSalario Base: " + salarioBase + " | Bonificacion: " 
        		+ calcularBonificacion() + " (" + porcentajeBonificacion + "%)" + "\nHoras Extra: " + horasExtra + " | Total Bruto: " + calcularSalarioTotal() + "\n";
    }
}
