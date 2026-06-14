package bbb;

import java.util.Scanner;

public class Test {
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

            pets[count].setName(name);
            count++;
        }

        System.out.println("\nPet List:");

        for (int i = 0; i < count; i++) {

            String petType;

            if (pets[i] instanceof DOg) {
                petType = "Dog";
            }
            else {
                petType = "Cat";
            }

            System.out.println(
                    pets[i].getName() + " - " + petType
            );
        }
    }
}