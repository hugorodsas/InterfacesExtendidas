//Interfaz con el metodo de conectar
public interface Bluetooth {
    default void conectar(){
        System.out.println("Conectando mediante Bluetooth...");
    }
}
