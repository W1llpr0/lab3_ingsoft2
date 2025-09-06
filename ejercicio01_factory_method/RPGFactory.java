package ejercicio01_factory_method;

public class RPGFactory extends GameFactory {
    @Override
    public Game createGame() {
        return new RPGGame();
    }
}
