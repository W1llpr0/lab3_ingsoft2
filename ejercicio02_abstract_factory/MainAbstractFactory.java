package ejercicio02_abstract_factory;

public class MainAbstractFactory {
    public static void main(String[] args) {
        // Cliente usando PCFactory
        GameElementFactory pcFactory = new PCFactory();
        Character pcCharacter = pcFactory.createCharacter();
        Weapon pcWeapon = pcFactory.createWeapon();

        System.out.println("=== Juego en PC ===");
        pcCharacter.attack();
        pcWeapon.use();

        // Cliente usando MobileFactory
        GameElementFactory mobileFactory = new MobileFactory();
        Character mobileCharacter = mobileFactory.createCharacter();
        Weapon mobileWeapon = mobileFactory.createWeapon();

        System.out.println("\n=== Juego en Mobile ===");
        mobileCharacter.attack();
        mobileWeapon.use();
    }
}
