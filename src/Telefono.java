//Clase que implementa Wifi y Bluetooth
//y que sobreescribe el metodo conectar
public class Telefono implements Wifi,Bluetooth{
    @Override
    public void conectar() {
        Wifi.super.conectar();

        System.out.println("Conexion realizada");
    }
}
