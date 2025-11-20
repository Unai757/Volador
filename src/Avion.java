public class Avion implements Volador {

    private String tipoVuelo;

    public Avion( String tipoVuelo) {

        this.tipoVuelo = tipoVuelo;
    }
//Sobreescribimos la clase volar() de la interfaz con los datos del avion
    @Override
    public void volar() {
        System.out.println("El avion vuela con un "+ tipoVuelo.toLowerCase());
    }

    @Override
    public void aterrizar() {
        System.out.println("Prueba");
    }
}
