/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package employee;

/**
 *
 * @author MINO
 */
import java.util.Scanner;
import java.util.*;

class SalaryCalc{
    String Name;
    String Gender;
    int Age;
    int Totalhoursinamonth;
    double Rateperhour;
//constructor
   SalaryCalc(int THM, double RPH){
        Totalhoursinamonth = THM;
        Rateperhour = RPH;
    }
// method to calc gross
    double gross(){
        return Totalhoursinamonth * Rateperhour;
    }
// method to calc netpay
    double netpay(){
        double grosspay = gross();
        if(grosspay < 500000){
            return grosspay;
        }else {
            return grosspay * 0.06;
        }
    }
}

public class Employee {

    public static void main(String[] args) {
       
        Scanner scr = new Scanner(System.in);

        System.out.print("Enter name:");
        String Name = scr.nextLine();

        System.out.print("Enter gender:");
        String Gender = scr.nextLine();
         
        System.out.print("Enter age:");
        int Age = scr.nextInt();
        
        System.out.print("Enter total hrs worked in a month:");
        int Totalhoursworkedinamonth = scr.nextInt();
        
        System.out.print("Enter Rate per hour:");
        double Rateperhour = scr.nextDouble();
        
        
        //create object for Salarycalc.
        SalaryCalc emp = new SalaryCalc(Totalhoursworkedinamonth,Rateperhour );
        double gross = emp.gross();
        double net = emp.netpay();
        
        System.out.print("\n-------Employee details-----");
        System.out.print("\nName:" +Name);
        System.out.print("\nGender:" +Gender);
        System.out.print("\nAge:" +Age);
        System.out.print("\nGross:" +gross);
        System.out.print("\nNetpay:" +net);
        
    }
    
}
