/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.kingslayer;

/**
 *
 * @author School work
 */
import java.util.*;
public class Container {
    //Declarations
   public  static int playerHealth = 100 ;
   public static int currentHealth = 100;
    public static int playerHealthInteval = 1;
    public static int playerMoney = 0 ;
   public String playerWeapon = playerWeapons[0];
    public int weaponPower = WeaponAttackPowers[0];
    public static int playerWeaponInterval = 0;

    public static int resurrectionStone = 0;
    public static int KingHealth = 1000;
    public static int easterEgg = 0;
    
    //Arrays declared to hold information
    public static String[] monsters ={"Slime","Goblin","Wolf","Dragon"};
    public static int[] monsterHealths = {20,30,50,300};
    public static int[] monsterAttackPowers ={5,20,40,100};
     public static int[] monsterGold={10,20,300,200};
    public static String[] playerWeapons ={"Normal Sword", "Intermediate Sword", "Advanced Sword","Legendary sword","God slayer"};
    public static int[] WeaponAttackPowers ={5,10,25,100,150};
    
   
    
    //This method prints the players stats
    public void playerStats(){
        System.out.println("*******************************************");
        System.out.println("Total health: "+currentHealth);
        System.out.println("Total money: "+playerMoney);
        System.out.println("Current weapon: "+playerWeapon);
        System.out.println("Weapon power: "+weaponPower);
        System.out.println("Resurrection stones: " + resurrectionStone);
    }
    
    //This method is used to fight the monsters
    public void cave(){
        
         boolean loop = true;
         
         
        Scanner scanner = new Scanner(System.in);
        System.out.println("(1) Slime ");
        System.out.println("(2) Goblin");
        System.out.println("(3) Wolf");
        System.out.println("(4) Dragon");
        System.out.println("(5) Exit to main menu");

        
        System.out.print("Pick a monster that you want to fight: ");
        int choice = Integer.parseInt(scanner.nextLine());
        if(choice == 5){
            System.out.println();
            
            }else{
        System.out.println("You are currently fighting a " + monsters[choice-1]);
        System.out.println("The total health of the monster is: "+monsterHealths[choice-1] );
        System.out.println("The attack power of the monster is: "+monsterAttackPowers[choice-1]);
        int monsterhealth = monsterHealths[choice-1];
        //loops runs until player runs away,dies or wins
        while(loop){
            System.out.println("*******************************************");
            System.out.println("Current monster health is: " + monsterhealth);
            System.out.println("Current player health is: " + currentHealth);
            
            System.out.println("(1) Attack");
            System.out.println("(2) Flee");
            System.out.print("Pick your choice: ");
            int choice2 = Integer.parseInt(scanner.nextLine());
            
            if(choice2 == 1){
                monsterhealth -=  weaponPower;
            
                System.out.println("You have attacked the " + monsters[choice-1] );
                //The dodge mechanic works only of the god sword has been acquired
                if(playerWeapon == playerWeapons[4] && Math.random() < 0.8){
                    System.out.println("*******************************************");
                    System.out.println("You have dodged an attack");
                
                }else{
                System.out.println("In return the " + monsters[choice-1] + " has attacked you for " + monsterAttackPowers[choice-1] + " health" );
                currentHealth -= monsterAttackPowers[choice-1];}
                System.out.println("*******************************************");
                if(monsterhealth == 0 || monsterhealth < 0){
                    System.out.println("The " + monsters[choice-1] +" has been defeated" );
                    System.out.println("You have been awarded "+ monsterGold[choice-1] + " gold");
                    playerMoney +=  monsterGold[choice-1];
                    
                loop = false;
                
                
                
                }else {
                
                
                if(resurrectionStone>=1){
                currentHealth += 200;
                resurrectionStone -=1;
                
                
                
                }else if(currentHealth == 0 || currentHealth <0){
                    System.out.println("You have died. Game over");
                    System.out.println("*******************************************");
                    exit();
                
                
                
                }

                }            
                

            
            }else{
                System.out.println("You have chosen the path of a coward and ran away");
                loop = false;
                System.out.println("*******************************************");
            
            
            
            }
            
       
        
        
        }
        }
        
        
 
    
    }
    //Ends the program
    public void exit(){
        
    System.exit(0);
    }
    
    //Used to buy equipment or increase health 
    public void store(){
    Scanner scanner = new Scanner(System.in);
    boolean loop = true;
    //loop runs until you exit the store
    while(loop){
        System.out.println("*******************************************");
        System.out.println("(1) Buy a new sword.");
        System.out.println("(2) Increase your max health.");
        System.out.println("(3) Buy a reseruction stone.");
        System.out.println("(4) Recover max health");
        System.out.println("(5) Exit the store.");
        System.out.print("Enter your choice: ");
        int choice =Integer.parseInt(scanner.nextLine());
        
        if(choice == 1){
            //Deals with the weapon name and power arrays
            System.out.println("(1) Intermediate sword(30 Gold) ");
            System.out.println("(2) Advanced sword(60 Gold)" );
            System.out.println("(3) Legendary sword(100 Gold)");
            System.out.println("(4) Back to shop menu");
            System.out.print("Enter your choice: ");
            int choice2 =Integer.parseInt(scanner.nextLine());
            if(choice2 == 1){
            if(playerMoney>=30){
            playerMoney -= 30;
            playerWeapon = playerWeapons[1];
            weaponPower = WeaponAttackPowers[1];
            playerWeaponInterval =1;
                System.out.println("You have bought an intermediate sword.");
            
            }else{
            
                System.out.println("You are incapable of buying an intermediate sword.");
            }
            
            
            
            }else if(choice2 == 2){
                
                if(playerMoney>=60){
            playerMoney -= 60;
            playerWeapon = playerWeapons[2];
            weaponPower = WeaponAttackPowers[2];
                System.out.println("You have bought an advanced sword.");
                playerWeaponInterval=2;
                }else{
                System.out.println("You are incapable of buying an advanced sword.");
                }
            
            
            }else if(choice2 == 3){
                
                if(playerMoney>=100){
            playerMoney -= 100;
            playerWeapon = playerWeapons[3];
            weaponPower = WeaponAttackPowers[3];
                System.out.println("You have bought a legendary sword.");
                playerWeaponInterval=3;
                }else{
                System.out.println("You are incapable of buying an advanced sword.");
                }
            
            
            }
            
            else{
                System.out.println("*******************************************");
                System.out.println();
            }
            
        
        
        
        
        }else if(choice ==2){
            System.out.println("*******************************************");
            System.out.println("You can increase your max health by 50 for 50 gold coins");
            System.out.println("You max out your health at 500");
            System.out.println("(1) Increase your health.");
            System.out.println("(2) Return to shop menu");
            System.out.print("Enter your choice: ");
            int choice2 =Integer.parseInt(scanner.nextLine());
            if(choice2 ==1){
            if(playerMoney >=50 && playerHealth < 500){
            playerHealth+=50;
            playerMoney-=50;
                System.out.println("You have increased your maximum health by 50");
                System.out.println("You current max health is " + playerHealth);
            
            
            }else{
                System.out.println("You are incapable of increasing your health");
            
            }
            
            
            
            }else{
                System.out.println();
            }
            
        
        
        
        
        }else if(choice == 3){
            System.out.println("This stone will allow you to revive after you have been killed");
            System.out.println("(1) Buy resurrection stone. Price: 500 ");
            System.out.println("(2) Return to shop menu");
            System.out.print("Choose your option: ");
             int choice2 =Integer.parseInt(scanner.nextLine());
             if(choice2 == 1){
                 if(playerMoney >=500){
                     playerMoney -=500;
             resurrectionStone++;
                 System.out.println("You have purchased a resurrection stone. You have "+resurrectionStone +" stone(s)");
                 }else{
                     System.out.println("Insufficient funds");
                 
                 }
             
             }else{
                 System.out.println("*******************************************");
                 System.out.println();
             
             
             }
            
        
        
        
        }else if(choice == 4){
            //Allows you to recoverlost health
                System.out.println("You can recover maximum health for 10 gold");
                System.out.println("(1) Recover");
                System.out.println("(2) Return to shop menu");
                System.out.print("Enter your choice: ");
                int choice2 =Integer.parseInt(scanner.nextLine());
                if(choice2 == 1){
                
                if(playerMoney >= 10 && currentHealth < playerHealth ){
                currentHealth = playerHealth;
                
                
                }else{
                    System.out.println("Insufficient health or player has max health.");
                
                
                }
                
                
                
                
                
                }
                
                
                
                
            
            
            }else{
            //Calls easteregg before exiting the store 
           EasterEgg(); 
        loop = false;
        
        
        }   
    }
    
    
    
     }
    // Used to fight the userper
    public void Userper(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("*******************************************");
        System.out.println("You are curruntly fighting the Userper King Joffery ");
        System.out.println("The userper gives you a choice to feild your loyalty before the final batttle.");
        System.out.println("(1) Fight");
        System.out.println("(2) Bend the knee");
        System.out.println("(3) Run away");
        System.out.print("Enter your choice: ");
        int choice = Integer.parseInt(scanner.nextLine());
        if(choice == 1){
            System.out.println("You have chosen to fight the userper.");
        boolean loop = true;
        
        int userperHealth = KingHealth;
        //Loop will run until player dies or wins or runs away
        while(loop){
            System.out.println("*******************************************");
            System.out.println("Current player health is: " +currentHealth);
            System.out.println("Userper health: "+userperHealth);
      
            System.out.println("(1) Attack");
            System.out.println("(2) Flee");
            System.out.print("Enter your choice: ");
            int choice2 = Integer.parseInt(scanner.nextLine());
            if(choice2 == 1){
                System.out.println("You have attacked the User");
                userperHealth -=weaponPower;
                //mechanic to allow player to occasionally dodge attacks
                if(playerWeapon == playerWeapons[4] && Math.random() < 0.8){
                    System.out.println("*******************************************");
                    System.out.println("You have dodged an attack");
                
                }else{
                System.out.println("In response the Userper has attacked you.");
                currentHealth -= 200;}
                if(currentHealth <=0 && resurrectionStone <= 0 ){
                    System.out.println("You have fought bravely");
                    exit();
                
                
                }else if(currentHealth <=0 && resurrectionStone > 0){
                    System.out.println("You have been broughtback to life with a resurrection stone.");
                    currentHealth +=200;
                    
                }else if(userperHealth <= 0){
                    System.out.println("You have defeated the userper and regained the throne");
                    System.out.println("You win");
                    exit();
                
                
                }
 
            }else{
            //Player will die unless random number is less than or equals to 0.7
            if(Math.random() <= 0.7){
                System.out.println("While trying to flee the king released a powerful attack and cut off your head");
            exit();
            
            }else{
                System.out.println();
                loop = false;
            }
            
          
            
            }
           
        
        }
        
     
        
        }else if(choice ==2){
            System.out.println("You have knelt and declared that the userper is the true king");
            exit();
     
        }else{
        System.out.println("*******************************************");
            System.out.println();
        }

    
    }
    
    
    //aMethod used for easter egg
    public void EasterEgg(){
        // only allows the easter egg to occur when random number less than 0.3 and this easter egg can only be played once
    if(Math.random() < 0.3 &&  easterEgg == 0){
        Scanner scanner = new Scanner(System.in);
        System.out.println("*******************************************");
        System.out.println("While travelling back to cabin you encounter a random masked women that recognises you as the former kings son and challeges you to a duel");
        System.out.println("(1) Accept the duel");
        System.out.println("(2) Refuse the duel");
        System.out.print("Enter your choice: ");
        
        int choice =Integer.parseInt(scanner.nextLine());
        
        if(choice == 1){
        boolean loop = true;
        int i=0;
        //Will loop until player meets conditions or dies
        while(loop){
            
            if(i ==0){
            System.out.println("Masked women's health: ????");
            System.out.println("Player Health: " + currentHealth);
            System.out.println("(1) Attack");
            System.out.println("(2) Flee");
            System.out.print("Enter your choice: ");
            int choice2 =Integer.parseInt(scanner.nextLine());
            
            if(choice2 ==1){
            System.out.println("You have attacked the Masked women");
                
                System.out.println("In response the Userper has attacked you.");
                currentHealth -= 500;
                
                if(currentHealth <=0 && resurrectionStone <= 0 ){
                    System.out.println("You have fought bravely to the brink of death but you have been spared.");
                    easterEgg =1;
                    currentHealth = playerHealth;
                    loop = false;
                    
                
                
                }else if(currentHealth <=0 && resurrectionStone > 0){
                    System.out.println("You have been broughtback to life with a resurrection stone.");
                    currentHealth +=200;
                    resurrectionStone --;
                    i ++;
                }else{
                
                i++;
                }
                
                
                
               
            }else{
            //Player will die unless random number is less than or equals to 0.7
            if(Math.random() <= 0.7){
                System.out.println("*******************************************");
                System.out.println("While trying to flee the Masked woman a powerful attack and cut off your head");
            exit();
            
            }else{
                System.out.println();
                easterEgg =1;
                loop = false;
            }
            
            }
            
            
            
            }else{
                System.out.println("*******************************************");
                System.out.println("The masked woman commends you for surviving one of her attacks and has gifted you her god ranked sword");
                System.out.println("This sword increases your attack power and allows you to occasionally dodge a attack");
                //Sets the player weapon and strength to god rank
              playerWeapon = playerWeapons[4];
              weaponPower = WeaponAttackPowers[4];
              easterEgg =1;
              currentHealth = playerHealth;
              loop = false;
            
            
            
            
            }
            
 
        }
          
        }
     
        }else{
            System.out.println();
        }
        
        
        

    }

    }
   //TutorialsPoint, 2024. JUnit – Overview. [online] Available at: https://www.tutorialspoint.com/junit/junit_overview.htm [Accessed 4 September 2025].


