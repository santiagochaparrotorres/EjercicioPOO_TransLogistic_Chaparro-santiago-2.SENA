package app;

public class Conductor {
    static String nombre;
    static String cedula;
    static double salarioBase;
    static double calcularPago;
    static int rutasAsignadas;

    public static void main(String[] args) {
        double v = Double.parseDouble(nombre + cedula +salarioBase + rutasAsignadas * 25000);
        System.out.println("Soy un conductor responsable del transporte de mercancías");

        System.out.println("Nombre: " + nombre);
        System.out.println("Cedula: " + cedula);
        System.out.println("Salario Base: " + salarioBase);
        System.out.println("Rutas Asignadas: " + rutasAsignadas);








    }


}
