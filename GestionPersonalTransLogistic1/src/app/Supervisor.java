package app;

public class Supervisor {
    static String nombre;
    static String cedula;
    static double salarioBase;
    static int personalaAcargo;

    public Supervisor(String nombreS, String cedulaS, double salarioBaseS, int personalACargoS) {
    }

    public static void main(String[] args) {

        double v = Double.parseDouble(nombre + cedula +salarioBase + personalaAcargo);
        System.out.println("Soy un supervisor de transporte y gestiono al personal");


    }

    public void calcularPago(double bono) {

    }

}
