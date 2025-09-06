package ejercicio03_singleton;

public class MainSingleton {
    public static void main(String[] args) {
        // Usando GameConfig (singleton clásico)
        GameConfig config = GameConfig.getInstance();
        config.setDifficulty("Hard");

        GameSession session = new GameSession();
        session.startSession();

        DatabaseManager db = new DatabaseManager();
        db.setup();

        // Usando NetworkConfig (singleton con enum)
        NetworkConfig.INSTANCE.setServer("192.168.1.10");
        NetworkManager network = new NetworkManager();
        network.connect();
    }
}
