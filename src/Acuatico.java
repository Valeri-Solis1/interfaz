public class Acuatico extends Vehiculo implements Vela {
    private String tipo;
    private int capacidadPasajeros;

    public Acuatico( int velocidadActual, int velocidadMaxima, String tipo, int capacidadPasajeros) {
        super(velocidadActual, velocidadMaxima);
        this.tipo = tipo;
        this.capacidadPasajeros = capacidadPasajeros;

    }

    @Override
    public void imprimir() {
        System.out.println("Tipo: " + tipo);
        System.out.println("Capacidad de personas: " + capacidadPasajeros);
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
        System.out.println("Revoluciones del motor acuático: " + revoluciones);
        return revoluciones;
    }

    @Override
    public int recomendarVelocidad(int velocidadViento){
        // Si el viento es muy fuerte o muy débil no se recomienda salir a navegar
        if(velocidadViento > 80){
            System.out.println("Viento muy fuerte (" + velocidadViento + " km/h): no se recomienda navegar.");
            return 0;
        }
        if(velocidadViento < 10){
            System.out.println("Viento muy débil (" + velocidadViento + " km/h): no se recomienda navegar.");
            return 0;
        }
        // Velocidad recomendada es la mínima entre la velocidad del viento y la velocidad máxima del vehículo
        int recomendada = Math.min(velocidadViento, velocidadMaxima);
        recomendada = Math.max(0, recomendada);
        System.out.println("Viento " + velocidadViento + " km/h -> recomendada " + recomendada + " km/h");
        return recomendada;
    }

}
