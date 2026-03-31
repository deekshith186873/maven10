package org.example;
import java.util.Scanner;

public class basicoperation {
        public static void main(String[] args) {
            double num1, num2;
            Scanner sc = new Scanner(System.in);

            // Input from user
            System.out.print("Enter first number: ");
            num1 = sc.nextDouble();

            System.out.print("Enter second number: ");
            num2 = sc.nextDouble();

            // Arithmetic operations
            double sum = num1 + num2;
            double difference = num1 - num2;
            double product = num1 * num2;

            System.out.println("\nResults:");
            System.out.println("Addition: " + sum);
            System.out.println("Subtraction: " + difference);
            System.out.println("Multiplication: " + product);

            // Division with check
            if (num2 != 0) {
                double division = num1 / num2;
                System.out.println("Division: " + division);
            } else {
                System.out.println("Division: Cannot divide by zero");
            }

            sc.close();
        }
    }

