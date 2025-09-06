package ejercicio03_singleton;

public class GameSession {
    public void startSession() {
        GameConfig config = GameConfig.getInstance();
        System.out.println("Iniciando sesión con dificultad: " + config.getDifficulty());
    }
}
