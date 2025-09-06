package ejercicio03_singleton;

public class DatabaseManager {
    public void setup() {
        GameConfig config = GameConfig.getInstance();
        System.out.println("Configurando base de datos con dificultad actual: " + config.getDifficulty());
    }
}
