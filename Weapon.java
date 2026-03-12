public class Weapon {

    private String name;
    private String type;
    private int damage;
    private boolean magical;

    public Weapon(String name, String type, int damage, boolean magical) {
        this.name = name;
        this.type = type;
        this.damage = damage;
        this.magical = magical;
    }

    public String getName() {
        return name;
    }

    public int getDamage() {
        return damage;
    }

    public boolean isMagical() {
        return magical;
    }

    public String toString() {
        return name + " | Tipus: " + type + " | Dany: " + damage;
    }

}