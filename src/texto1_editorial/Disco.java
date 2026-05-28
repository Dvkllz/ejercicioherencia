package texto1_editorial;

public class Disco extends Publicacion {
    private float duracionMinutos;

    public Disco(String titulo, int precio, float duracionMinutos) {
        super(titulo, (float) precio);
        this.duracionMinutos = duracionMinutos;
    }

    @Override
    public void mostrar() {
        super.mostrar();
        System.out.println("Duración: " + duracionMinutos + " minutos");
    }
}