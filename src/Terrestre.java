public class Terrestre extends Vehiculo implements Motor {
    private int cantidadLlantas;
    private String uso;

    public Terrestre(int cantidadLlantas, String uso, int velocidadActual, int velocidadMaxima) {
        super(velocidadActual, velocidadMaxima);
        this.cantidadLlantas = cantidadLlantas;
        this.uso = uso;
    
    }
        @Override
    public void imprimir() {
        System.out.println("Uso: " + uso);
        System.out.println("Cantidad de llantas: " + cantidadLlantas);
        super.imprimir();
    }

    @Override
    public void acelerar(int velocidad) {
        super.acelerar(velocidad);
    }

    @Override
    public void frenar(int velocidad) {
        super.frenar(velocidad);
    }

    public int calcularRevolucionesMotor(int fuerza, int radio) {
        int revoluciones = fuerza * radio;
        System.out.println("Revoluciones del motor: " + revoluciones);
        return revoluciones;
    }

}
