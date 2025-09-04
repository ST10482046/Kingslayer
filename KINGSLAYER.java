/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.kingslayer;

/**
 *
 * @author School work
 */
import java.util.*;
public class KINGSLAYER {

    public static void main(String[] args) {
        Container container = new Container();

        Scanner scanner = new Scanner(System.in);
        System.out.println("SLAY THE USERPER");
        System.out.println("A false king has taken your fathers throne and sluaghtered your family.Your job as his"
                + " first born son is to slay the infiltrating king and gain back the throne");
        //loop runs until you end the program
        while(true){
        System.out.println("*******************************************");
        System.out.println("(1) Display your fighting power");
        System.out.println("(2) Enter the cave");
        System.out.println("(3) Go to the shop");
        System.out.println("(4) Fight the userper");
        System.out.println("(5) Field your loyalty to the king(Exit program)");
        System.out.print("Enter your choice: ");
        int Menuchoice = Integer.parseInt(scanner.nextLine());
        
       switch(Menuchoice){
       case 1: container.playerStats();
       break;
       case 2 : container.cave();
       break;
       case 3: container.store();
       break;
       case 4: container.Userper();
       break;
       case 5: container.exit();
       break;
       case 6: container.EasterEgg();
        
        
    }
        
        
        
        }
    
    
    
    }
}
