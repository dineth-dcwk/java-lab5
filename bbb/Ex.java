package bbb;

import java.util.Scanner;

public class Ex{

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Pet[] pets = new Pet[100];
        int count = 0;

        while (true) {

            System.out.print("Enter pet name: ");
            String name = input.nextLine();

            if (name.equals("STOP")) {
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

            count++;
        }

        System.out.println("\nCats:");

        for (int i = 0; i < count; i++) {

            if (pets[i] instanceof Cat) {

                Cat cat = (Cat) pets[i];

                System.out.println(
                        "Name: " + cat.getName() +
                                ", Type: Cat" +
                                ", Coat Color: " + cat.getCoatColor()
                );
            }
        }

        System.out.println("\nDogs:");

        for (int i = 0; i < count; i++) {

            if (pets[i] instanceof DOg) {

                DOg dog = (DOg) pets[i];

                System.out.println(
                        "Name: " + dog.getName() +
                                ", Type: Dog" +
                                ", Weight: " + dog.getWeight()
                );
            }
        }

        input.close();
    }
}
