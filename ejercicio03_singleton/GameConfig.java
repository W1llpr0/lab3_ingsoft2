package ejercicio03_singleton;

public class GameConfig {
    private static GameConfig instance;
    private String difficulty = "Normal";

    // Constructor privado
    private GameConfig() {}

    // Método estático sincronizado (lazy initialization)
    public static synchronized GameConfig getInstance() {
        if (instance == null) {
            instance = new GameConfig();
        }
        return instance;
    }

    // Getters y Setters
    public String getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }
}
