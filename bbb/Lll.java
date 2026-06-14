package bbb;

import java.util.Scanner;

public class Lll{

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Pet[] pets = new Pet[100];
        Cat[] cats = new Cat[100];
        DOg[] dogs = new DOg[100];

        int petCount = 0;
        int catCount = 0;
        int dogCount = 0;

        // Initial Input
        while (true) {

            System.out.print("Enter pet name: ");
            String name = input.nextLine();

            if (name.equalsIgnoreCase("STOP")) {
                break;
            }

            System.out.print("Enter type (c/d): ");
            char type = input.nextLine().charAt(0);

            if (type == 'c') {

                Cat cat = new Cat();

                cat.setName(name);

                System.out.print("Enter coat color: ");
                cat.setCoatColor(input.nextLine());

                pets[petCount++] = cat;
                cats[catCount++] = cat;
            }

            else if (type == 'd') {

                DOg dog = new DOg();

                dog.setName(name);

                System.out.print("Enter weight: ");
                dog.setWeight(Double.parseDouble(input.nextLine()));

                pets[petCount++] = dog;
                dogs[dogCount++] = dog;
            }
        }

        int choice;

        do {

            System.out.println("\nMENU");
            System.out.println("1. Add Cat");
            System.out.println("2. Add Dog");
            System.out.println("3. Remove Cat");
            System.out.println("4. Remove Dog");
            System.out.println("0. Quit");

            System.out.print("Choice: ");
            choice = Integer.parseInt(input.nextLine());

            switch (choice) {

                case 1:

                    Cat newCat = new Cat();

                    System.out.print("Name: ");
                    newCat.setName(input.nextLine());

                    System.out.print("Coat Color: ");
                    newCat.setCoatColor(input.nextLine());

                    cats[catCount++] = newCat;
                    pets[petCount++] = newCat;

                    break;

                case 2:

                    DOg newDog = new DOg();

                    System.out.print("Name: ");
                    newDog.setName(input.nextLine());

                    System.out.print("Weight: ");
                    newDog.setWeight(
                            Double.parseDouble(input.nextLine()));

                    dogs[dogCount++] = newDog;
                    pets[petCount++] = newDog;

                    break;

                case 3:

                    System.out.print("Enter cat name to remove: ");
                    String removeCatName = input.nextLine();

                    for (int i = 0; i < catCount; i++) {

                        if (cats[i].getName().equalsIgnoreCase(removeCatName)) {

                            for (int j = i; j < catCount - 1; j++) {
                                cats[j] = cats[j + 1];
                            }

                            cats[catCount - 1] = null;
                            catCount--;

                            break;
                        }
                    }

                    for (int i = 0; i < petCount; i++) {

                        if (pets[i].getName().equalsIgnoreCase(removeCatName)) {

                            for (int j = i; j < petCount - 1; j++) {
                                pets[j] = pets[j + 1];
                            }

                            pets[petCount - 1] = null;
                            petCount--;

                            break;
                        }
                    }

                    break;

                case 4:

                    System.out.print("Enter dog name to remove: ");
                    String removeDogName = input.nextLine();

                    for (int i = 0; i < dogCount; i++) {

                        if (dogs[i].getName().equalsIgnoreCase(removeDogName)) {

                            for (int j = i; j < dogCount - 1; j++) {
                                dogs[j] = dogs[j + 1];
                            }

                            dogs[dogCount - 1] = null;
                            dogCount--;

                            break;
                        }
                    }

                    for (int i = 0; i < petCount; i++) {

                        if (pets[i].getName().equalsIgnoreCase(removeDogName)) {

                            for (int j = i; j < petCount - 1; j++) {
                                pets[j] = pets[j + 1];
                            }

                            pets[petCount - 1] = null;
                            petCount--;

                            break;
                        }
                    }

                    break;

                case 0:

                    System.out.println("Program Ended");
                    break;

                default:

                    System.out.println("Invalid Choice");
            }

            System.out.println("\nCurrent Cats:");

            for (int i = 0; i < catCount; i++) {

                System.out.println(
                        cats[i].getName() +
                                " - " +
                                cats[i].getCoatColor());
            }

            System.out.println("\nCurrent Dogs:");

            for (int i = 0; i < dogCount; i++) {

                System.out.println(
                        dogs[i].getName() +
                                " - " +
                                dogs[i].getWeight());
            }

        } while (choice != 0);

        input.close();
    }
}