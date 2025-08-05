/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package bsl1;
import java.util.Scanner;

/**
 *
 * @author vinnie
 */
public class Bsl1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
      //TODO code application logic here
        //Scanner input =new Scanner(System.in);
        /*stem.out.println("Enter your name");
        String name = input.nextLine();
       // System.out.println(name);
        
        System.out.println("Enter your age");
        int age =input.nextInt();
       // System.out.println(age);
        int height =input.nextInt();
        System.out.println("Enter your age");
        //System.out.println(height);
        System.out.println("you are "+name+ "you age is"+age+"and height of "+height+"m");
        
        //project 2
        
        
       //Scanner input = new Scanner(System.in);
       System.out.println("Enter your marks please");
       int marks =input.nextInt();
       if(marks>90){
           System.out.println("you  scored A");}
       else if(marks<  90){
        System.out.println("you scored B");}
       else if (marks >60){
               System.out.println("you are failure");}
        
        */
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your name:");
        String name =scanner.nextLine();
       // System.out.println(name);
        System.out.println("Enter your age:");
       int age =scanner.nextInt();
        System.out.println("Enter your height:");
       double height =scanner.nextDouble();
        System.out.println("Are you  a studennt:");
       boolean student =scanner.nextBoolean();
        System.out.println("Enter your favourite Number");
        int fav =scanner.nextInt();
        System.out.println("you name is "+name+ "you are "+age+""
                + "years and height of"+height+"m  you are student" +student+"your best number doubled is"+fav+"" );
        
        
    
    }
    
}
