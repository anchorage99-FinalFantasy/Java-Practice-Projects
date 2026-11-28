/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package home.temperatures_fahrenheit_celsius_converts;

/**
 *
 * @author Derek
 */

import java.util.Scanner;
/**
 *The public class has to be the same as the file name.
 *That goes for even if it has no spaces and underscore. 
 */        
public class Temperatures_Fahrenheit_Celsius_converts {

 // (Need to know why I had to put lines 20 - 30 first.?)   
        public static double fahrenheitToCelsius (double fahrenheit){
            return (fahrenheit - 32)* 5.0 / 9.0;
        }
        public static double celsiusToFahrenheit (double celsius) {
            return (celsius * 9.0 / 5.0) + 32;
        }
        
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
        
        System.out.println(" Hello the following is going to ask you what "
                + "temperature you like to convert.");
        
        System.out.print (" Enter the temperature value: ");
        double temp = scanner.nextDouble();
        
        System.out.print (" Convert to (C)elsius or(F)ahrenheit? ");
        String targetUnit = scanner.next().trim().toUpperCase();
        
        if (targetUnit.equals("C")) {
            double converted = fahrenheitToCelsius(temp);
            System.out.printf ("%.1f°F is %.1f°C%n", temp, converted);
        } else if (targetUnit.equals ("F")) {
            double converted = celsiusToFahrenheit(temp);
            
            System.out.printf ("%.1f°C is %.1f°F%n", temp, converted);
        } else {
            System.out.println ("Invalid choice. Please enter C or F.");
        }
        scanner.close();
    }
}