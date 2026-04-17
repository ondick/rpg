import java.util.*;

public class Game {

    Scanner sc = new Scanner(System.in);

    // Postup metody: jméno → vytvoření postavy → staty → itemy → menu
    public void start() throws InterruptedException {
        System.out.println("Program začal.");
        // 🎓 ZÁKLAD 6: načtení jména
        System.out.println("Zadej jméno:");
        String name = sc.nextLine();
        name.trim();
        name.substring(0,1).toUpperCase();
        Character player = new Character(name);

        player.generateStats();



        for (int i =0;i<3;i++){
            player.addItem("mec");
        }

        int choice;
        // 🎓 ZÁKLAD 11: menu
        do {
            System.out.println("-------------------------------------------------------------------");
            System.out.println("1 - vypiš postavu");
            System.out.println("2 - souboj");

            /* ⭐ BONUS 3: přidávání a odebrání itemů uživatelem pomocí menu - zde jen odkomentuj, více níže
            System.out.println("3 - přidej item");
            System.out.println("4 - odeber item"); */

            System.out.println("5 - konec");
            System.out.println("-------------------------------------------------------------------");
            // TODO načti volbu (patří do 🎓 ZÁKLAD 11)
            choice = sc.nextInt();

            if (choice == 1) {
                // TODO vypiš postavu (patří do 🎓 ZÁKLAD 11)
                player.printInfo();
            }

            if (choice == 2) {
                // TODO vytvoř nepřítele (Character) (patří do 🎓 ZÁKLAD 11)
                // TODO zavolej fight() (patří do 🎓 ZÁKLAD 11)
                Character player2 = new Character("protivnik");
                player2.generateStats();
                fight(player,player2);
            }

            // ⭐ BONUS 3:
            if (choice == 3) {
                // TODO načti item a přidej ho (patří do ⭐ BONUS 3)
            }

            if (choice == 4) {
                // TODO načti index a odeber item (patří do ⭐ BONUS 3)
            }

            System.out.println();
        } while (choice != 5);

        System.out.println("Program skončil.");
    }

    /**
     * 🎓 ZÁKLAD 12: metoda fight
     *
     * Metoda simuluje souboj mezi dvěma postavami.
     * Postavy se střídají v útocích, dokud mají oba více než 0 HP.
     *
     * Průběh:
     * - nejdříve útočí postava {@code a} na {@code b}
     * - pokud {@code b} přežije, útočí zpět na {@code a}
     *
     * ⭐ BONUS 4:
     * - kritický zásah (20% šance na vyšší poškození)
     *
     * ⭐ BONUS 5:
     * - pokud má postava item "lektvar", může se vyléčit
     *
     * Na konci metoda vypíše vítěze.
     *
     * @param a první postava (začíná)
     * @param b druhá postava
     */
    public void fight(Character a, Character b) throws InterruptedException {
        Random rand = new Random();
        int poradi = 1;
        System.out.println("Souboj začíná!");

        while (a.getHp() > 0 && b.getHp() > 0) {
            if(poradi == 1){
                for(int i = 0;i < a.getInventory().size();i++){
                    if (a.getInventory().get(i).equalsIgnoreCase("lektvar")){
                        a.setHp(a.getHp() + 5);
                    }
                }
                System.out.println(a.getName() + " útočí na " + b.getName());
                int damage = a.getAttack();
                if (rand.nextInt(100) < 20) {
                    damage *= 3;
                    System.out.println("!!! KRITICKÝ ZÁSAH !!!");
                }
                b.setHp(b.getHp() - damage);
                System.out.println(a.getName() + " udelil " + a.getAttack() + " poskozeni ");
                System.out.println(b.getName() + " ma " + b.getHp() + " zivotu");
                Thread.sleep(1000);
                poradi = 2;
            }else{
                for(int i = 0;i < b.getInventory().size();i++){
                    if (b.getInventory().get(i).equalsIgnoreCase("lektvar")){
                        b.setHp(a.getHp() + 5);
                    }
                }
                System.out.println(b.getName() + " útočí na " + a.getName());
                int damage = b.getAttack();
                if (rand.nextInt(100) < 20) {
                    damage *= 3;
                    System.out.println("!!! KRITICKÝ ZÁSAH !!!");
                }
                a.setHp(a.getHp() - damage);
                System.out.println(b.getName() + " udelil " + b.getAttack() + " poskozeni ");
                System.out.println(a.getName() + " ma " + a.getHp() + " zivotu");
                Thread.sleep(1000);
                poradi = 1;
            }
        }
        if (a.getHp() > 0) {
            System.out.println(a.getName() + " Vyhral");
        }else{
            System.out.println(b.getName() + " Vyhral");
        }
        }

        /* hint: zkus použít while cyklus
         - cyklus běží dokud mají oba HP > 0
         - a útočí na b  ( patří do 🎓 ZÁKLAD 12)*/

        // ⭐ BONUS 4: kritický zásah =  s pravděpodobností 20 % způsobí 3x vyšší poškození

        // TODO kontrola jestli b žije (patří do 🎓 ZÁKLAD 12)

        // ⭐ BONUS 5: pokud má hráč "lektvar", může se vyléčit (čili v poli item, položku s nazvem "lektvar")

        // TODO b útočí na a (patří do 🎓 ZÁKLAD 12)

        // TODO výpis vítěze (patří do 🎓 ZÁKLAD 12)
}