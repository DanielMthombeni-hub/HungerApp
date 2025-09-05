/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package hungerapp;

import java.util.Scanner;

/**
 *
 * @author RC_Student_lab
 */
public class HungerApp {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Hi, what is yor name? ");
        String name = sc.nextLine();
        
        System.out.println("Hi " + name + "what is your favourite "+ "meal? ");
        String favmeal = sc.nextLine();
        
        System.out.println(name +" are you hungry? ");
        String hungry = sc.nextLine().toLowerCase();
        
        while(hungry.equals("yes")){
            System.out.println("You can take another bite of "+ favmeal);
            
            System.out.println(name + "are you still hungry? ");
            hungry = sc.nextLine().toLowerCase();
        }
        System.out.println("You are now full");
    }
    
}
