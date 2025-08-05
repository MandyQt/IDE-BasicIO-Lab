/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package git;

import java.util.Scanner;

/**
 *
 * @author PC
 */
public class Git {

    public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
          
        System.out.println("Enter name: ");
        String name = sc.nextLine();
        
        System.out.println("Enter Age: ");
        int age = sc.nextInt();
        
        System.out.println("Helo"+ name + "," + "you are "+age+" years old");
        
        int year = 2025;
        int year60 = year + (60-age);
        
        System.out.print("You will turn 60 in the year " + year60+"." );
        
        
       
        
    }
    
}
