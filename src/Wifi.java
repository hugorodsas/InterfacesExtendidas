//Interfaz con el metodo conectar
public interface Wifi {
    default void conectar(){
        System.out.println("Conectando mediante wifi...");
    }
}
