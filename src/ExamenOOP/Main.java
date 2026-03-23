package ExamenOOP;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ListadoEmpleados listado = new ListadoEmpleados();

        System.out.println("Bienvenido al Sistema de Gestión de Empleados");
        
        System.out.println();

        int opcion;

        
    //Muestra el Menú Principal    
        do {
            System.out.println("MENÚ: ");
            System.out.println();
            System.out.println("1. Añadir empleado");
            System.out.println("2. Listar empleados");
            System.out.println("3. Buscar empleado por DNI");
            System.out.println("4. Modificar horas extra");
            System.out.println("5. Modificar bonificación");
            System.out.println("6. Modificar precio hora extra");
            System.out.println("7. Eliminar empleado");
            System.out.println("8. Ver estadísticas");
            System.out.println("9. Salir");
            System.out.print("Elige una opción: ");

            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {

                case 1:
                	
                    System.out.print("DNI: ");
                    String dni = sc.nextLine();

                    if (listado.buscarDni(dni) != null) {
                        System.out.println("ERROR: Ya existe un empleado con ese DNI");
                        break;
                    }

                    System.out.print("Nombre completo: ");
                    String nombre = sc.nextLine();

                    System.out.print("Salario base mensual: ");
                    double salario = sc.nextDouble();

                    System.out.print("Porcentaje bonificación (0-30): ");
                    double bonificacion = sc.nextDouble();
                    
                    System.out.print("Horas extra del empleado: ");
                    int horasExtra = sc.nextInt();

                    Empleado nuevo = new Empleado(dni, nombre, salario, bonificacion);

                    if (listado.anadirEmpleado(nuevo)) {
                        System.out.println("El empleado ha sido añadido correctamente");
                    } else {
                        System.out.println("No se ha podido añadir el empleado");
                    }
                    break;

                case 2:
                	
                    listado.listarTodos();
                    break;

                case 3:
                	
                    System.out.print("Introduce un DNI: ");
                    String dniBuscar = sc.nextLine();
                    Empleado encontrado = listado.buscarDni(dniBuscar);
                    if (encontrado != null) {
                        System.out.println(encontrado);
                    } else {
                        System.out.println("No existe ese empleado");
                    }
                    break;

                case 4:
                	
                    System.out.print("DNI: ");
                    String dniHoras = sc.nextLine();
                    System.out.print("Nuevas cantidad de horas extra: ");
                    int horas = sc.nextInt();
                    if (listado.modificarHorasExtra(dniHoras, horas)) {
                        System.out.println("Horas extra modificadas");
                    } else {
                        System.out.println("No se ha podido modificar");
                    }
                    break;

                case 5:
                	
                    System.out.print("DNI: ");
                    String dniBon = sc.nextLine();
                    System.out.print("Nuevo porcentaje (0-30): ");
                    double porcentaje = sc.nextDouble();
                    if (listado.modificarBonificacion(dniBon, porcentaje)) {
                        System.out.println("Bonificación modificada");
                    } else {
                        System.out.println("Error al modificar bonificación");
                    }
                    break;

                case 6:
                	
                    System.out.print("Nuevo precio por hora extra: ");
                    double nuevoPrecio = sc.nextDouble();
                    Empleado.setPrecioHoraExtra(nuevoPrecio);
                    System.out.println("Precio actualizado");
                    break;

                case 7:
                	
                    System.out.print("DNI: ");
                    String dniEliminar = sc.nextLine();
                    if (listado.eliminarPorDni(dniEliminar)) {
                        System.out.println("El empleado ha sio eliminado");
                    } else {
                        System.out.println("Ese empleado no existe");
                    }
                    break;

                case 8:
                    System.out.println("Gasto total en bonificaciones: " +
                            listado.calcularBonificaciones());
                    System.out.println("Empleados de alto desempeño:");
                    listado.empleadosAltoDesempenio();
                    break;

                case 9:
                    System.out.println("Gracias por usar el sistema. ¡Hasta pronto!");
                    break;

                default:
                    System.out.println("Esta opcion no es valida, elige otra");
            }

        } while (opcion != 9);

        sc.close();
    }
}
