package ejercicio01_factory_method;

public abstract class GameFactory {
    // Método fábrica
    public abstract Game createGame();

    // Método que usa el objeto creado
    public void playGame() {
        Game game = createGame();
        game.play();
    }
}
