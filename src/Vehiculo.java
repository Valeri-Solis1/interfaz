public abstract class Vehiculo {
    protected int velocidadActual;
    protected int velocidadMaxima;


    public Vehiculo(int velocidadActual, int velocidadMaxima) {
        this.velocidadActual = velocidadActual;
        this.velocidadMaxima = velocidadMaxima;

    }
    public void imprimir(){
        System.out.println("Velocidad Actual: " + velocidadActual + " Km/h" + "\nVelocidad Maxima: " + velocidadMaxima + " Km/h");
    }
    public void acelerar(int velocidad){
        if(velocidadActual + velocidad <= velocidadMaxima){
            velocidadActual += velocidad;
        } else {
            velocidadActual = velocidadMaxima;
        }

        System.out.println("Acelerando... Velocidad actual: " + velocidadActual);
    }
    public void frenar(int velocidad){
        if(velocidadActual - velocidad >= 0){
            velocidadActual -= velocidad;
        } else {
            velocidadActual = 0;
        }
        System.out.println("Frenando... velocidad actual: " + velocidadActual + " km/h");
    }




}
