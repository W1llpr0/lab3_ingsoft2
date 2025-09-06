package ejercicio03_singleton;

public class NetworkManager {
    public void connect() {
        String server = NetworkConfig.INSTANCE.getServer();
        System.out.println("Conectando al servidor: " + server);
    }
}
