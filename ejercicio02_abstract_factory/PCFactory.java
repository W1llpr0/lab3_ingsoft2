package ejercicio02_abstract_factory;

public class PCFactory implements GameElementFactory {
    @Override
    public Character createCharacter() {
        return new PCWarrior();
    }

    @Override
    public Weapon createWeapon() {
        return new PCSword();
    }
}
