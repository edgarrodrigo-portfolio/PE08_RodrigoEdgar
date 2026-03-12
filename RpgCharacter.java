import java.util.Random;

public class RpgCharacter {

    private String name;
    private String race;
    private int age;

    private int health;
    private int mana;
    private int stamina;

    private int strength;
    private int dexterity;
    private int constitution;
    private int intelligence;
    private int wisdom;
    private int charisma;

    private Weapon[] weapons;
    private int weaponCount;

    private boolean defending;

    public RpgCharacter(String name, String race, int age,
                        int strength, int dexterity, int constitution,
                        int intelligence, int wisdom, int charisma) {

        this.name = name;
        this.race = race;
        this.age = age;

        this.strength = strength;
        this.dexterity = dexterity;
        this.constitution = constitution;
        this.intelligence = intelligence;
        this.wisdom = wisdom;
        this.charisma = charisma;

        this.health = constitution * 50;
        this.mana = intelligence * 30;
        this.stamina = 100;

        weapons = new Weapon[5];
        weaponCount = 0;

        defending = false;
    }

    public String getName() {
        return name;
    }

    public String getRace() {
        return race;
    }

    public int getHealth() {
        return health;
    }

    public int getStamina() {
        return stamina;
    }

    public void addWeapon(Weapon weapon) {

        if (weaponCount < weapons.length) {

            weapons[weaponCount] = weapon;
            weaponCount++;

        }

    }

    public int calculateDamage() {

        int damage = strength;

        // FALTA aplicar correctamente el daño del arma

        return damage;

    }

    public int attack(RpgCharacter enemy, Random random) {

        int damage = calculateDamage();

        stamina = stamina + 15;

        if (stamina > 100) {
            stamina = 100;
        }

        return enemy.receiveAttack(damage, random);

    }

    public int receiveAttack(int damage, Random random) {

        if (dodge(random)) {
            return 0;
        }

        if (defending) {
            damage = damage / 2;
        }

        health = health - damage;

        if (health < 0) {
            health = 0;
        }

        defending = false;

        return damage;

    }

    public boolean dodge(Random random) {

        if (stamina < 50) {
            return false;
        }

        double chance = (dexterity - 5) * 3.33;
        int number = random.nextInt(100) + 1;

        return number <= chance;

    }

    public void defend() {

        defending = true;

        stamina = stamina - 20;

        if (stamina < 0) {
            stamina = 0;
        }

    }

    public void checkStamina(RpgCharacter character, int stamina) {

        if (stamina < 10) {
            System.out.println(character.getName() + " ha perdut. Esta massa cansat per continuar el combat.");

        }

        else if (stamina < 50) {
                System.out.println(character.getName() + " te menys de 50 de stamina.");
                System.out.println("No pot esquivar. Nomes pot atacar.");
        }
        else if (stamina > 50) {
            System.out.println(character.getName() + " te mes de 50 de stamina.");
            System.out.println("Pot atacar i esquivar.");
        }

    }

    public boolean isAlive() {
        return health > 0;
    }

    public String getShortDescription() {

        return name + " | Vida: " + health + " | Stamina: " + stamina;

    }

}
