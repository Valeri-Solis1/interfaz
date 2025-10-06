public class App {
    public static void main(String[] args) throws Exception {

        System.out.println("--- Vehículo Terrestre ---");
        Terrestre camioneta = new Terrestre(4, "particular", 0, 120);
        System.out.println("\nCamioneta:");
        camioneta.imprimir();
        camioneta.acelerar(50);
        camioneta.frenar(20);
        camioneta.calcularRevolucionesMotor(100, 5);


        System.out.println("\n--- Vehículo Acuático ---");
        Acuatico moto = new Acuatico(30, 80, "velero", 6);
        System.out.println("\nMoto de agua:");
        moto.imprimir();
        moto.acelerar(30);
        moto.frenar(10);
        moto.calcularRevolucionesMotor(80, 3);
        moto.recomendarVelocidad(100);





    }
}
