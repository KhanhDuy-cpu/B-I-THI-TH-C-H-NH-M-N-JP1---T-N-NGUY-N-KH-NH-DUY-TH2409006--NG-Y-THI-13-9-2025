package org.example;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Computer> computerList = new ArrayList<>();
        System.out.print("how many computers do you want?");
        int PCnumber = 0;
        try {
            PCnumber = scanner.nextInt();
            if (PCnumber <= 0)
            {
                System.out.println("enter number:");
                return;
            }
        }
        catch (InputMismatchException e) {
            System.out.println("invalid. enter again an integer.");
            return;
        }
        scanner.nextLine();
        for (int i = 0; i < PCnumber; i++) {
            System.out.println("entering computer information" + (i + 1));
            int id = -1;
            int year = -1;
            double price = -1.0;
            while (id < 0) {
                try {
                    System.out.print("computer ID: ");
                    id = scanner.nextInt();
                    if (id < 0) System.out.println("ID cannot be negative, please try again.");
                } catch (InputMismatchException e) {
                    System.out.println("Invalid input, please enter an integer.");
                    scanner.next();
                }
            }
            scanner.nextLine();
            System.out.print("Enter Manufacturer: ");
            String manufacturer = scanner.nextLine();
            while (year <= 1940) {
                try {
                    System.out.print("Enter Year of Manufacture: ");
                    year = scanner.nextInt();
                    if (year <= 1940) System.out.println("enter a valid year( > 1940).");
                } catch (InputMismatchException e) {
                    System.out.println("invalid , enter an integer.");
                    scanner.next();
                }
            }
            while (price < 0) {
                try {
                    System.out.print("enter price: ");
                    price = scanner.nextDouble();
                    if (price < 0) System.out.println("price cannot be negative");
                } catch (InputMismatchException e) {
                    System.out.println("invalid , enter a number:");
                    scanner.next();
                }
                scanner.nextLine();
                Computer newComputer = new Computer(id, manufacturer, year, price);
                computerList.add(newComputer);
            }

            System.out.println("-------Computer Inventory----------");
            if (computerList.isEmpty()) {
                System.out.println("No computers have been added.");
            } else {
                for (Computer computer : computerList) {
                    computer.displayInfo();
                }
            }
        }
    }
}