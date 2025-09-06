package ejercicio01_factory_method;

public class MainFactory {
    public static void main(String[] args) {
        GameFactory rpgFactory = new RPGFactory();
        GameFactory fpsFactory = new FPSFactory();

        System.out.println("Creando un RPG:");
        rpgFactory.playGame();

        System.out.println("\nCreando un FPS:");
        fpsFactory.playGame();
    }
}
