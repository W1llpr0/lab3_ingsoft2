package ejercicio02_abstract_factory;

public class MobileFactory implements GameElementFactory {
    @Override
    public Character createCharacter() {
        return new MobileWarrior();
    }

    @Override
    public Weapon createWeapon() {
        return new MobileSword();
    }
}
