package ejercicio01_factory_method;

public class FPSFactory extends GameFactory {
    @Override
    public Game createGame() {
        return new FPSGame();
    }
}
