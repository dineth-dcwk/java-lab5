package bbb;

import java.util.Scanner;

public class Example {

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
                pets[count] = new DOg();
            }
            else if (type == 'c') {
                pets[count] = new Cat();
            }
            else {
                System.out.println("Invalid type!");
                continue;
            }

            pets[count].setName(name);
            count++;
        }

        System.out.println("\nCats:");

        for (int i = 0; i < count; i++) {
            if (pets[i] instanceof Cat) {
                System.out.println(pets[i].getName());
            }
        }

        System.out.println("\nDogs:");

        for (int i = 0; i < count; i++) {
            if (pets[i] instanceof DOg) {
                System.out.println(pets[i].getName());
            }
        }

        input.close();
    }
}