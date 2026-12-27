package ProgrammingElements.Level2;

import java.util.Scanner;

public class TravelComputation {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter traveller name: ");
        String name = input.nextLine();

        System.out.print("Enter starting city: ");
        String fromCity = input.nextLine();

        System.out.print("Enter via city: ");
        String viaCity = input.nextLine();

        System.out.print("Enter destination city: ");
        String toCity = input.nextLine();

        System.out.print("Enter distance from starting city to via city: ");
        double distanceFromToVia = input.nextDouble();

        System.out.print("Enter time in minutes from starting city to via city: ");
        int timeFromToVia = input.nextInt();

        System.out.print("Enter distance from via city to destination: ");
        double distanceViaToFinalCity = input.nextDouble();

        System.out.print("Enter time in minutes from via city to destination: ");
        int timeViaToFinalCity = input.nextInt();

        double totalDistance = distanceFromToVia + distanceViaToFinalCity;

        int totalTime = timeFromToVia + timeViaToFinalCity;

        System.out.println("The Total Distance travelled by " + name
                + " from " + fromCity + " to " + toCity
                + " via " + viaCity + " is " + totalDistance
                + " km and the Total Time taken is "
                + totalTime + " minutes");

        input.close();
    }
}
