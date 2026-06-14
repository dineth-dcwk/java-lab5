package bbb;

import java.util.Scanner;

public class Ddd{

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Pet[] pets = new Pet[100];
        int count = 0;

        // Input pets
        while (true) {

            System.out.print("Enter pet name: ");
            String name = input.nextLine();

            if (name.equalsIgnoreCase("STOP")) {
                break;
            }

            System.out.print("Enter type (d/c): ");
            char type = input.nextLine().charAt(0);

            if (type == 'd') {

                DOg dog = new DOg();

                dog.setName(name);

                System.out.print("Enter weight: ");
                double weight = Double.parseDouble(input.nextLine());

                dog.setWeight(weight);

                pets[count] = dog;
            }

            else if (type == 'c') {

                Cat cat = new Cat();

                cat.setName(name);

                System.out.print("Enter coat color: ");
                String color = input.nextLine();

                cat.setCoatColor(color);

                pets[count] = cat;
            }

            else {
                System.out.println("Invalid pet type!");
                continue;
            }

            count++;
        }

        // Print Cats
        System.out.println("\nCats:");

        for (int i = 0; i < count; i++) {

            if (pets[i] instanceof Cat) {

                Cat cat = (Cat) pets[i];

                System.out.println(
                        "Name: " + cat.getName()
                                + ", Type: Cat"
                                + ", Coat Color: " + cat.getCoatColor()
                );
            }
        }

        // Print Dogs
        System.out.println("\nDogs:");

        for (int i = 0; i < count; i++) {

            if (pets[i] instanceof DOg) {

                DOg dog = (DOg) pets[i];

                System.out.println(
                        "Name: " + dog.getName()
                                + ", Type: Dog"
                                + ", Weight: " + dog.getWeight()
                );
            }
        }

        // Create Dog Array
        DOg[] dogs = new DOg[count];
        int dogCount = 0;

        for (int i = 0; i < count; i++) {

            if (pets[i] instanceof DOg) {

                dogs[dogCount] = (DOg) pets[i];
                dogCount++;
            }
        }

        // Calculate Statistics
        if (dogCount > 0) {

            double min = dogs[0].getWeight();
            double max = dogs[0].getWeight();
            double total = 0;

            for (int i = 0; i < dogCount; i++) {

                double weight = dogs[i].getWeight();

                total += weight;

                if (weight < min) {
                    min = weight;
                }

                if (weight > max) {
                    max = weight;
                }
            }

            double average = total / dogCount;

            System.out.println("\nDog Statistics");
            System.out.println("Average Weight = " + average);
            System.out.println("Minimum Weight = " + min);
            System.out.println("Maximum Weight = " + max);
        }
        else {
            System.out.println("\nNo dogs found.");
        }

        input.close();
    }
}
