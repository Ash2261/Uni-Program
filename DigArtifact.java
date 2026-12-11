import java.util.Random;
import java.util.Scanner;

public class DigArtifact {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        Random random = new Random();

        int health = 100;
        int ammo = 30;
        int level = 1;
        int xp = 0;
        int kills = 0;
        int damage = 20;
        int headshot = 100;
        int maxAmmo = 30;

        System.out.println("==========================");
        System.out.println("  WELCOME TO THE WARZONE!");
        System.out.println("==========================");
        System.out.println("Please enter your username");
        String name = input.nextLine();

        System.out.println("Choose Your Loadout");
        System.out.println("1. Assault");
        System.out.println("2. Breacher");
        System.out.println("3. Sniper");

        int Loadout = input.nextInt();

        if (Loadout == 1) {
            damage = 20;
            health = 100;
            ammo = 60;
            maxAmmo = 60;
            System.out.println("Assault Class Selected");
        }else if (Loadout == 2) {
            damage = 30;
            health = 100;
            ammo = 40;
            maxAmmo = 60;
            System.out.println("Breacher Class Selected");
        }else if (Loadout == 3) {
            damage = 40;
            health = 100;
            ammo = 20;
            maxAmmo = 20;
            System.out.println("Sniper Class Selected");

        }boolean playing = true;

        while (playing && health >0) {
            System.out.println("-----WARZONE-----");
            System.out.println("1. Start Game");
            System.out.println("2. Player Stats");
            System.out.println("3. Quit Game");
            

            System.out.print("Choose:");
            int choice = input.nextInt();

        if (choice ==1) {

            boolean fighting = true;
            while (fighting && health > 0) {
        

        System.out.println("Welcome To The Warzone");
        System.out.println("An enemy has approached you, select what you would like to do!");
        int enemyHealth = random.nextInt(51)+50;

        while (enemyHealth > 0 && health>0) {
            System.out.println("Your Health: " + health);
            System.out.println("Your Ammo: " + ammo);
            System.out.println("Enemy Health: " + enemyHealth);

            System.out.println("What would you like to do?");
            System.out.println("1. Shoot Enemy");
            System.out.println("2. Reload Gun");
            System.out.println("3. Run Away");

            System.out.println("Choose: ");
            int action = input.nextInt();

            if (action ==1) {
                if (ammo > 0) {

                    ammo--;

                    int headshotChance = random.nextInt(100) +1;

                    if (headshotChance <= 20) {

                        int headshotDamage = damage * 2;

                        enemyHealth -= headshotDamage;

                        if (enemyHealth <0) {
                            enemyHealth = 0;
                        }

                        System.out.println("HEADSHOT!");
                        System.out.println("You dealt " + headshotDamage + " damage");

                    }else {

                        enemyHealth -= damage;

                        if (enemyHealth <0) {
                            enemyHealth = 0;
                        }

                        System.out.println("Enemy has been hit!");
                        System.out.println("You dealt " + damage + " damage");
                    
                    }
                    
                    System.out.println("Enemy remaining health: " + enemyHealth);

                    if (enemyHealth > 0) {

                        int enemyDamage = random.nextInt(16) + 5;

                        health -= enemyDamage;

                        System.out.println("Enemy attacked you!");
                        System.out.println("You lost " + enemyDamage + " health!");
                        
                        if (health < 0) {
                            health = 0;
                        }
                    }
 

                } else {
                    System.out.println("You have no ammo! Reload Your Gun!");
                }


            }else if (action == 2) {

                ammo = maxAmmo;

                System.out.println("You reloaded your gun!");
                System.out.println("Ammo: " + ammo);

            }else if (action == 3) {

                System.out.println("You ran away from the enemy!");
                System.out.println("Another enemy is approaching!");
                
                break;
            
            }else {

                System.out.println("Invalid Choice");

        } 

    
        }

        if (enemyHealth <= 0 && health > 0) {

            System.out.println("ENEMY HAS BEEN DEFEATED!");

            kills++;
            xp+= 50;

            System.out.println("You earned 50XP!");
            System.out.println("Total XP: " + xp);
            System.out.println("Total Kills: " + kills);

            while (xp>= level * 100) {

                level++;
                

                System.out.println("You have Leveled Up!");
                System.out.println("You are now Level: " + level);
                
            }

            System.out.println("1. Continue Playing");
            System.out.println("2. Exit Game");

            System.out.println("Choose: ");
            int nextChoice = input.nextInt();

            if (nextChoice == 1) {

                System.out.println("Another enemy is approaching!");

            }else if (nextChoice == 2) {

                System.out.println("Thank you for playing, " + name);
                fighting = false;
                playing = false;
            }else {
                System.out.println("Invalid Choice! Returning to main menu.");
                fighting = false;
            }
        }else if (choice ==2) {
            System.out.println("-----Player Stats-----");
            System.out.println("Username: " + name);
            System.out.println("Health: " + health);
            System.out.println("Level: " + level);
            System.out.println("XP: " + xp);
            System.out.println("Kills: " + kills);
            System.out.println("Damage: " + damage);

        }else if (choice ==3) {

            System.out.println("Thanks for playing, " +name + "!");
            playing = false;
        }else{

            System.out.println("Invalid Choice! Try Again");
        }

        }
        if (health<= 0) {

            System.out.println("GAME OVER!");
            System.err.println("You have been killed " +name +"!");
            System.out.println("Level: " +level);
            System.out.println("Kills: " +kills);
        }
        

        }
    
}
    }
}
