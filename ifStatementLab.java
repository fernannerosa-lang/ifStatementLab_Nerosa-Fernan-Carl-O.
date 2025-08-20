/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package joel;
import java.util.Scanner;
/**
 *
 * @author Student
 */
public class Joel {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        
        Scanner input=new Scanner(System.in);
            System.out.println("Problem #1");
            System.out.println("please enter your age");
                int Age=input.nextInt();//integer since mao ni ge ask
                
                    if (Age<13) {
                            System.out.println("you are a minor");
                    } else if (Age<=19) {
                                System.out.println("you are a teenager");
                                    }
                                    else {
                                    System.out.println("you are a adult");
                    }
                    System.out.println("problem #2");
                    System.out.println("today temperature celsius");
                        double temp=input.nextDouble();//double since mao ni ge ask
                        
                            if (temp<0){
                                System.out.println("freezing point");
                            }
                            else if (temp<=25){
                                        System.out.println("normal");
                                    }
                            else {
                                                System.out.println("hot");
                                    }
                     
                    System.out.println("problem #3");
                    System.out.println("test score");
                        int Score=input.nextInt();
                        
                            if (Score>=90) {
                                      System.out.println("Exellent");
                            }
                            else if (Score <=75){
                                System.out.println("good");
                            }
                            else {
                                System.out.println("need improvement");
                            }
                        
                    System.out.println("problem #4");
                    System.out.println("radius of a circle");
                        double rad=input.nextDouble();
                            
                        double area=Math.PI * Math.pow(rad,2);
                        double circumference=2*Math.PI*rad;
                    System.out.println("The area is " + area + ".");
                    System.out.println("The circumference is " + circumference + ".");
                    
                        if (rad<=0) {
                            System.out.println("invalid radius");
                        }
                     System.out.println("problem #5");
                     System.out.println("Enter an integer.");
                        int integer=input.nextInt();
                        
                            if (integer%2==0) {
                                System.out.println(integer +"is an even number.");
                            }   else{
                                System.out.println(integer + " is an odd number");18
                            }
                    }
    }

        // TODO code application logic here
