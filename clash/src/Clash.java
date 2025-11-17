import java.util.*;

class Card {
    String name;
    int elixirCost;

    public Card(String name, int elixirCost) {
        this.name = name;
        this.elixirCost = elixirCost;
    }

    public Troop summon() {
        return new Troop(name, 100, 20, 1);
    }

    @Override
    public String toString() {
        return name + " (Elisir: " + elixirCost + ")";
    }
}

class Troop {
    String name;
    int health;
    int damage;
    int speed;
    int position = 0;

    public Troop(String name, int health, int damage, int speed) {
        this.name = name;
        this.health = health;
        this.damage = damage;
        this.speed = speed;
    }

    public void move() {
        position += speed;
    }

    public void attack(Troop enemy) {
        enemy.health -= this.damage;
    }

    public boolean isDead() {
        return health <= 0;
    }
}

class Player {
    String name;
    int elixir = 5;
    List<Card> deck = new ArrayList<>();
    List<Troop> troops = new ArrayList<>();

    public Player(String name) {
        this.name = name;
    }

    public void addCard(Card c) {
        deck.add(c);
    }

    public boolean playCard(int index) {
        if (index < 0 || index >= deck.size()) return false;

        Card c = deck.get(index);
        if (elixir < c.elixirCost) {
            System.out.println("Non hai abbastanza elisir!");
            return false;
        }

        elixir -= c.elixirCost;
        troops.add(c.summon());
        System.out.println(name + " ha evocato " + c.name + "!");
        return true;
    }

    public void regenerateElixir() {
        if (elixir < 10) elixir++;
    }
}

public class Clash {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Player player = new Player("Giocatore");
        Player enemy = new Player("Nemico");

        // Aggiungo carte al mazzo
        player.addCard(new Card("Cavaliere", 3));
        player.addCard(new Card("Arcere", 2));
        player.addCard(new Card("Gigante", 5));

        enemy.addCard(new Card("Goblin", 2));
        enemy.addCard(new Card("Orco", 3));

        System.out.println("=== MINI CLASH ROYALE ===");

        while (true) {
            System.out.println("\n--- Turno ---");
            System.out.println("Elisir: " + player.elixir);

            // Mostra carte
            System.out.println("Carte disponibili:");
            for (int i = 0; i < player.deck.size(); i++) {
                System.out.println(i + ") " + player.deck.get(i));
            }

            System.out.print("Scegli una carta (o -1 per saltare): ");
            int choice = sc.nextInt();

            if (choice != -1) player.playCard(choice);

            // Nemico gioca casualmente
            if (Math.random() < 0.5)
                enemy.playCard((int)(Math.random() * enemy.deck.size()));

            // Movimento truppe
            moveAndFight(player, enemy);
            moveAndFight(enemy, player);

            // Elisir
            player.regenerateElixir();
            enemy.regenerateElixir();
        }
    }

    public static void moveAndFight(Player p, Player e) {
        for (Troop t : p.troops) {
            if (e.troops.isEmpty()) {
                t.move();
                System.out.println(t.name + " avanza alla posizione " + t.position);
            } else {
                Troop enemy = e.troops.get(0);
                t.attack(enemy);
                System.out.println(t.name + " attacca " + enemy.name + " → vita rimasta: " + enemy.health);

                if (enemy.isDead()) {
                    System.out.println(enemy.name + " è stato sconfitto!");
                    e.troops.remove(enemy);
                }
            }
        }
    }
}
