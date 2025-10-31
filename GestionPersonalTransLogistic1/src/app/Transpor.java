package app;

import java.util.Scanner;

public class Transpor {
    private static Scanner scanner;
    Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        interface Reportable {
            String generarReporte();
        }
                System.out.println("=================================================");
                System.out.println("  GESTIÓN DE PERSONAL - TransLogistic            " );
                System.out.println("=================================================");

                // 1. Pedir por teclado los datos y crear los objetos

                // DATOS DEL CONDUCTOR 
                System.out.println("--- INGRESO DE DATOS DEL CONDUCTOR ---");
                System.out.print("Nombre del Conductor: ");
                String nombreC = scanner.nextLine();
                System.out.print("Cédula del Conductor: ");
                String cedulaC = scanner.nextLine();
                System.out.print("Salario Base del Conductor: ");
                double salarioBaseC = scanner.nextDouble();
                System.out.print("Rutas Asignadas: ");
                int rutasAsignadasC = scanner.nextInt();
                scanner.nextLine(); // Consumir el salto de línea


                Empleado conductor  = new Empleado(nombreC, cedulaC, salarioBaseC, rutasAsignadasC);

                //  DATOS DEL MECÁNICO
                System.out.println("\n--- INGRESO DE DATOS: MECÁNICO ---");
                System.out.print("Nombre del Mecánico: ");
                String nombreM = scanner.nextLine();
                System.out.print("Cédula del Mecánico: ");
                String cedulaM = scanner.nextLine();
                System.out.print("Salario Base del Mecánico: ");
                double salarioBaseM = scanner.nextDouble();
                System.out.print("Vehículos Revisados: ");
                int vehiculosRevisadosM = scanner.nextInt();
                scanner.nextLine(); // Consumir el salto de línea

                Empleado mecanico = new Empleado(nombreM, cedulaM, salarioBaseM, vehiculosRevisadosM);

                // DATOS DEL SUPERVISOR
                System.out.println("\n--- INGRESO DE DATOS: SUPERVISOR ---");
                System.out.print("Nombre del Supervisor: ");
                String nombreS = scanner.nextLine();
                System.out.print("Cédula del Supervisor: ");
                String cedulaS = scanner.nextLine();
                System.out.print("Salario Base del Supervisor: ");
                double salarioBaseS = scanner.nextDouble();
                System.out.print("Personal a Cargo: ");
                int personalACargoS = scanner.nextInt();
                scanner.nextLine(); // Consumir el salto de línea

                Empleado supervisor = new Empleado(nombreS, cedulaS, salarioBaseS, personalACargoS);


                Empleado[] personal = new Empleado[3];
        conductor = null;
        personal[0] = conductor;
                personal[1] = mecanico;
                personal[2] = supervisor;

                System.out.println("\n=================================================");
                System.out.println("  3. RESULTADOS POLIMÓRFICOS Y CÁLCULO DE PAGO  ");
                System.out.println("=================================================");
   for (Empleado emp : personal) {
                    System.out.println("\n-------------------------------------------------");


                    String tipoObjeto = emp.getClass().getSimpleName();
                    System.out.println("Tipo de Empleado: " + tipoObjeto);
                    mostrarInfoBasica();


                    System.out.println("Rol: " + emp.describir());


                    double pago = emp.calcularPago();
                    System.out.println("Cálculo de Pago: $" + String.format("%.2f", pago));

                    System.out.println("-------------------------------------------------");
                }


                System.out.println("\n=================================================");
                System.out.println("  4. PRUEBA DE MÉTODOS ESPECÍFICOS Y SOBRECARGADOS  ");
                System.out.println("=================================================");


                System.out.println("\n*** Pruebas Conductor ***");
                conductor.trabajar(); // Método especifico simple
                conductor.trabajar(8); // Método sobrecargado


                System.out.println("\n*** Pruebas Mecánico ***");
                mecanico.repararVehiculo("ABC-123"); // Método especifico


                System.out.println("\n*** Pruebas Supervisor ***");
                supervisor.coordinar(); // Método especifico
                double bono = 500000.0;
                double pagoConBono = supervisor.calcularPago(bono); // Método sobrecargado
                System.out.println("Pago sin bono (Base + 15%): $" + String.format("%.2f", supervisor.calcularPago()));
                System.out.println("Pago con bono extra de $" + String.format("%.2f", bono) + ": $" + String.format("%.2f", pagoConBono));


                System.out.println("\n=================================================");
                System.out.println("  5. GENERACIÓN DE REPORTE (Interfaz Reportable)  ");
                System.out.println("=================================================");


                System.out.println(conductor.generarReporte());

                Reportable reportable = (Reportable) conductor;
                System.out.println("\nReporte usando la interfaz 'Reportable':");
                System.out.println(reportable.generarReporte());

                System.out.println("\n=================================================");
                System.out.println("            PROGRAMA FINALIZADO ✅               ");
                System.out.println("=================================================");

                scanner.close();
            }

    private static void mostrarInfoBasica() {
    }
}