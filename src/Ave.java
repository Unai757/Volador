public class Ave implements Volador {
    private String tipoVuelo;

    public Ave(String tipoVuelo) {
        this.tipoVuelo = tipoVuelo;
    }

    @Override
    public void volar() {
        System.out.println("El ave vuela con "+ tipoVuelo.toLowerCase());
    }

    @Override
    public void aterrizar() {

    }
}
