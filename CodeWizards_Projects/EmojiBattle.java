interface Describable {
    public void printDescription();
}

abstract class Character {
    private int maxHealth;
    private int attackStrength;
    private int currentHealth;

    public Character(int maxHealth, int attackStrength) {
        this.maxHealth = maxHealth;
        this.attackStrength = attackStrength;
        this.currentHealth = maxHealth;
    }

    public int getAttackStrength() {
        return this.attackStrength;
    }

    public int getCurrentHealth() {
        return this.currentHealth;
    }

    public boolean isAlive() {
        return this.currentHealth > 0;
    }

    public void sustainDamage(int damage) {
        System.out.println(this.getClass().getSimpleName() + " sustaining damage: " + damage);
        this.currentHealth -= damage;
    }

    public abstract int attack();
    
    public void restoreHealth(){
        this.currentHealth = this.maxHealth;
    }
}


class Wizard extends Character implements Describable {
    public Wizard(int health, int attackStrength) {
        super(health, attackStrength);
    }

    public void printDescription() {
        System.out.println("Character: -- Wizard -- 🧙");
    }

    public int attack() {
        System.out.println("Wizard is attacking!");
        return this.getAttackStrength();
    }
}


class Demon extends Character implements Describable {
    public Demon(int health, int attackStrength) {
        super(health, attackStrength);
    }

    public void printDescription() {
        System.out.println("Character: -- Demon -- 😈");
    }

    public int attack() {
        System.out.println("Demon is attacking!");
        return this.getAttackStrength();
    }
}


class Location implements Describable {
    private final String name;
    private final String emoji;

    public Location(String name, String emoji) {
        this.name = name;
        this.emoji = emoji;
    }

    public void printDescription() {
        System.out.println("Location: -- " + this.name + " -- " + this.emoji);
    }
}

class ScoreBoard implements Describable{
    private final Character character1;
    private final Character character2;
    private int c1Wins;
    private int c2Wins;
    
    public ScoreBoard(Character character1, Character character2){
        this.character1 = character1;
        this.character2 = character2;
        this.c1Wins = 0;
        this.c2Wins = 0;
    }
    public void addWin(Character winner){
        if(winner == this.character1){
            this.c1Wins++;
        }
        else{
            this.c2Wins++;
        }
    }
    public void printDescription(){
        System.out.println("######## SCORE BOARD ########");
        System.out.println("Demon Wins: " + c2Wins);
        System.out.println("Wizard Wins: " + c1Wins);
        System.out.println("#############################");
    }
    public void printSeries(){
        if (c1Wins > c2Wins){
            System.out.println(this.character1.getClass().getSimpleName() + " wins the series!");
        }
        else{
            System.out.println(this.character2.getClass().getSimpleName() + " wins the series!");
        }
    }
}

public class EmojiBattle {
    public static void main(String[] args) {
        Wizard wizard = new Wizard(100, 10);
        Demon demon = new Demon(50, 20);
        Location fightLocation = new Location("Ireland", "🇮🇪");
        ScoreBoard scoreBoard = new ScoreBoard(wizard, demon);
        
        System.out.println("Are you ready for an Emoji Battle?");

        Describable[] describables = { wizard, demon, fightLocation };

        for (Describable describable : describables) {
            describable.printDescription();
        }
        
        for (int i=1; i < 4; i++){
            System.out.println("Round " + i + ":");
            Character winner = emojiBattle(wizard, demon);
            printWinnerInfo(winner, i);
            wizard.restoreHealth();
            demon.restoreHealth();
            scoreBoard.addWin(winner);
            scoreBoard.printDescription();
        }
        scoreBoard.printSeries();
    }   

    public static int getRandomNumber() {
        return (int) Math.floor(Math.random() * 2);
    }

    public static Character emojiBattle(Character c1, Character c2) {
        while (c1.isAlive() && c2.isAlive()) {
            if (getRandomNumber() == 0) {
                c2.sustainDamage(c1.attack());
                
            } else {
                c1.sustainDamage(c2.attack());
            }
            printCharacterInfo(c1);
            printCharacterInfo(c2);
        }
        if (c1.isAlive()) {
            return c1;
        } else {
            return c2;
        }
    }

    public static void printCharacterInfo(Character character) {
        System.out.println("\n########### CHARACTER INFO ###########\n");
        System.out.println("Character: " + character.getClass().getSimpleName());
        System.out.println("Health: " + character.getCurrentHealth());
        System.out.println("\n######################################\n");
    }

    public static void printWinnerInfo(Character winner, int round) {
        System.out.println("\n########### WINNER INFO #############\n");
        System.out.println(winner.getClass().getSimpleName() + " is the winner!");
        System.out.println(winner.getClass().getSimpleName() + " wins Round " + round);
        System.out.println("\n#####################################\n");
    }
}
