public class Main {
    public static void main(String[] args) {

        // Crear objetos usando la clase padre
        Animal miPerro = new Perro();
        Animal miGato = new Gato();

        // Llamar métodos
        miPerro.hacerSonido();
        miPerro.dormir();

        miGato.hacerSonido();
        miGato.dormir();
    }
}