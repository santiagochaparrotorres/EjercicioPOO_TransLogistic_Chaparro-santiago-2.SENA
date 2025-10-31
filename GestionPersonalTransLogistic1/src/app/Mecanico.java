package app;

public class Mecanico {
    static String nombre;
    static String cedula;
    static double salarioBase;
    static int vehiculosRevisados;

    public Mecanico(String nombreM, String cedulaM, double salarioBaseM, int vehiculosRevisadosM) {
    }

    public static void main(String[] args) {

        double v = Double.parseDouble(nombre + cedula + salarioBase + vehiculosRevisados * 20000);
        System.out.println("Soy un mecanico y realizo mantenimineto preventivo");




    }

    public void repararVehiculo(String s) {
    }
}
