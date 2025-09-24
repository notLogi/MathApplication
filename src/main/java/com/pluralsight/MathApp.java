package com.pluralsight;

public class MathApp {
    public static void main(String[] args) {
        //Question 1
        double bobSalary = 6000.58;
        double garySalary = 4023.38;
        double highestSalary;
        highestSalary = Math.max(bobSalary, garySalary);
        System.out.println("The highest salary is: " + highestSalary);

        //Question 2
        double carPrice = 60000.49;
        double truckPrice = 20000.13;
        System.out.println("The cheapest is: " + Math.min(carPrice, truckPrice));

        //Question 3
        float radiusOfCircle = 7.25f;
        System.out.println("The radius is: " + (Math.pow(radiusOfCircle, 2) * Math.PI));

        //Question 4
        double rootOfNumber = 5.0;
        System.out.println("The square root of the number is: " + Math.sqrt(rootOfNumber));

        //Question 5
        double x1 = 5;
        double y1 = 10;
        double x2 = 85;
        double y2 = 50;

        double distance = Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1,  2));
        System.out.println("The distance is: " + distance);

        //Question 6
        float absoluteValue = -3.8f;
        System.out.println("The absolute value of this number is: " + Math.abs(absoluteValue));

        //Question 7
        System.out.println("A random value between 0 and 1 is: " + Math.random());

        //Question 8
        int minutesPerHour = 60;
        int hoursPerDay = 24;
        int secondsPerMinute = 60;
        int millisecondsPerSecond = 1000;
        System.out.println("The amount of minutes in 24 days are: " + (minutesPerHour * hoursPerDay * 24));
        System.out.println("The amount of milliseconds in 24 days are: " + (long)minutesPerHour * hoursPerDay * 24 * millisecondsPerSecond * secondsPerMinute);
    }



}
