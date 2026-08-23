/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.percentages;

/**
 *
 * @author LENOVO
 */
import java.util.Scanner;
public class Percentages {

    public static void main(String[] args) {
     Scanner input = new Scanner(System.in);
     
     System.out.println("Enter The First Number;");
     double num1 = input.nextDouble();
     
     System.out.println("Enter The Second Number:");
     double num2 = input.nextDouble();
     
     computePercent(num1,num2);
     computePercent(num2,num1);
     
     input.close();
    }
    
    public static void computePercent(double first, Double second){
        
       double percentage = (first/second)*100;
       
       System.out.println(first + "is" + percentage + "percent of" + second +".");
       
    }
    
}
