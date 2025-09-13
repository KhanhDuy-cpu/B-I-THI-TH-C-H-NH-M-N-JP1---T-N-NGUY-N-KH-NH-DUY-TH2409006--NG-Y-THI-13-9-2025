package org.example;

public class Computer {
    private int number;
    private String manufacturer;
    private int year;
    private double price;

    public Computer(int number, String manufacturer, int year, double price) {
        this.setNumber(number);
        this.setManufacturer(manufacturer);
        this.setYear(year);
        this.setPrice(price);
    }
    public int getNumber() {
        return number;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public int getYear() {
        return year;
    }

    public double getPrice() {
        return price;
    }
    public void setNumber(int number) {
        this.number = number;
    }
    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }
    public void setYear(int year) {
        if (year > 1940) {
            this.year = year;
        } else {
            System.out.println("invalid, year of manufacture must be a valid year");
        }
    }
    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        } else {
            System.out.println("invalid, price cannot be negative");
        }
    }
    public void displayInfo() {
        System.out.println("computer id: " + this.number);
        System.out.println("manufacturer: " + this.manufacturer);
        System.out.println("year of manufacture: " + this.year);
        System.out.println("price: " + this.price);
    }
}