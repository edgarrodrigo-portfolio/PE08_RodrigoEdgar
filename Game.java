import java.util.Random;
import java.util.Scanner;

public class Game {

    private Scanner scanner;
    private Random random;

    private RpgCharacter[] characters;
    private int characterCount;

    public Game() {

        scanner = new Scanner(System.in);
        random = new Random();

        characters = new RpgCharacter[10];
        characterCount = 0;

    }

    public static void main(String[] args) {

        Game game = new Game();
        game.start();

    }

    public void start() {

        int option;

        do {

            showMenu();
            option = readInt("Selecciona una opcio: ");

            if (option == 1) {
                createCharacter();
            }

            if (option == 2) {
                listCharacters();
            }

            if (option == 3) {
                playSimpleCombat();
            }

        } while (option != 4);

    }

    private void showMenu() {

        System.out.println();
        System.out.println("===== JOC RPG =====");
        System.out.println("1. Crear personatge");
        System.out.println("2. Llistar personatges");
        System.out.println("3. Combat 1 vs 1");
        System.out.println("4. Sortir");

    }

    private void createCharacter() {

        String name = readText("Nom: ");
        int age = readInt("Edat: ");
        String race = readText("Raça (Huma, Elf, Orc, Nan): ");

        int[] stats = createStats();

        RpgCharacter character = new RpgCharacter(name, race, age, stats[0], stats[1], stats[2], stats[3], stats[4], stats[5]);

        giveWeapons(character);

        characters[characterCount] = character;
        characterCount++;

        System.out.println("Personatge creat.");

    }

    private int[] createStats() {

        int[] stats = {5,5,5,5,5,5};
        int points = 30;

        while (points > 0) {

            int pos = random.nextInt(6);

            if (stats[pos] < 20) {

                stats[pos]++;
                points--;

            }

        }

        return stats;

    }

    private void giveWeapons(RpgCharacter character) {

        if (character.getRace().equalsIgnoreCase("Huma")) {
            character.addWeapon(new Weapon("Espasa", "Espasa", 30, false));
        }

        if (character.getRace().equalsIgnoreCase("Elf")) {
            character.addWeapon(new Weapon("Arc", "Arc", 30, false));
        }

        if (character.getRace().equalsIgnoreCase("Orc")) {
            character.addWeapon(new Weapon("Destral", "Destral", 35, false));
        }

        if (character.getRace().equalsIgnoreCase("Nan")) {
            character.addWeapon(new Weapon("Martell", "Martell", 35, false));
        }

    }

    private void listCharacters() {

        if (characterCount == 0) {

            System.out.println("No hi ha personatges.");
            return;

        }

        for (int i = 0; i < characterCount; i++) {

            System.out.println((i + 1) + ". " +
                    characters[i].getShortDescription());

        }

    }

    private void playSimpleCombat() {

        if (characterCount < 2) {

            System.out.println("Necessites 2 personatges.");
            return;

        }

        listCharacters();
        int p1 = readInt("Jugador 1 tria personatge: ") - 1;

        listCharacters();
        int p2 = readInt("Jugador 2 tria personatge: ") - 1;

        RpgCharacter player1 = characters[p1];
        RpgCharacter player2 = characters[p2];

        RpgCharacter current = player1;
        RpgCharacter enemy = player2;

        while (player1.isAlive() && player2.isAlive()) {

            System.out.println();
            System.out.println("Torn de " + current.getName());

            current.checkStamina(current, current.getStamina());

            if (current.getStamina() < 10) {
                return;
            }

            System.out.println("1. Atacar");
            System.out.println("2. Defensar");

            int action = readInt("Opcio: ");

            if (action == 1) {

                int damage = current.attack(enemy, random);

                if (damage == 0) {

                    System.out.println(enemy.getName() +
                            " esquiva l'atac.");

                } else {

                    System.out.println(current.getName() +
                            " fa " + damage + " de dany.");

                }

            }

            if (action == 2) {

                current.defend();
                System.out.println(current.getName() +
                        " es defensa.");

            }

            if (!enemy.isAlive()) {

                System.out.println(current.getName() +
                        " guanya el combat.");

                return;

            }

            RpgCharacter temp = current;
            current = enemy;
            enemy = temp;

        }

    }

    private String readText(String msg) {

        System.out.print(msg);
        return scanner.nextLine();

    }

    private int readInt(String msg) {

        System.out.print(msg);
        return Integer.parseInt(scanner.nextLine());

    }

}