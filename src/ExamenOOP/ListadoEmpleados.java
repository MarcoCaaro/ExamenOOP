package ExamenOOP;

import java.util.ArrayList;

/**
 * Gestion de la lista de empleados
 */

public class ListadoEmpleados {

    private ArrayList<Empleado> listaEmpleados;

    public ListadoEmpleados() {
        listaEmpleados = new ArrayList<>();
    }

    /**
     * Añadimos un empleado si no existe otro con el mismo DNI
     */
    
    public boolean anadirEmpleado(Empleado empleado) {
        if (buscarDni(empleado.getDniEmpleado()) == null) {
            listaEmpleados.add(empleado);
            return true;
        }
        return false;
    }

    /**
     * Lista todos los empleados
     */
    public void listarTodos() {
    	
        if (listaEmpleados.isEmpty()) {
            System.out.println("No hay ningun empleado registrado");
        } else {
            for (Empleado e : listaEmpleados) {
                System.out.println(e);
            }
        }
    }

    /**
     * Busca un empleado por el DNI
     */
    public Empleado buscarDni(String dniEmpleado) {
    	
        for (Empleado e : listaEmpleados) {
            if (e.getDniEmpleado().equalsIgnoreCase(dniEmpleado)) {
                return e;
            }
        }
        return null;
    }

    /**
     * Modifica las horas extra de un empleado
     */
    public boolean modificarHorasExtra(String dniEmpleado, int nuevasHoras) {
        Empleado e = buscarDni(dniEmpleado);
        if (e != null) {
            e.setHorasExtra(nuevasHoras);
            return true;
        }
        return false;
    }

    /**
     * Modifica la bonificación de un empleado
     */
    public boolean modificarBonificacion(String dniEmpleado, double nuevoPorcentaje) {
        Empleado e = buscarDni(dniEmpleado);
        if (e != null && nuevoPorcentaje >= 0 && nuevoPorcentaje <= 30) {
            e.setPorcentajeBonificacion(nuevoPorcentaje);
            return true;
        }
        return false;
    }

    /**
     * Elimina un empleado por DNI
     */
    public boolean eliminarPorDni(String dniEmpleado) {
        Empleado e = buscarDni(dniEmpleado);
        if (e != null) {
            listaEmpleados.remove(e);
            return true;
        }
        return false;
    }

    /**
     * Calcula el gasto total en bonificaciones
     */
    public double calcularBonificaciones() {
        double total = 0;
        for (Empleado e : listaEmpleados) {
            total += e.calcularBonificacion();
        }
        return total;
    }

    /**
     * Lista empleados con alto desempeño
     */
    public void empleadosAltoDesempenio() {
        boolean encontrado = false;
        
        for (Empleado e : listaEmpleados) {
            if (e.indicarAltoDesempeño()) {
                System.out.println(e);
                encontrado = true;
            }
        }
        if (!encontrado) {
            System.out.println("No hay empleados con alto desempeño");
        }
    }
}
