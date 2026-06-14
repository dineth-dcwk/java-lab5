package bbb;

public class Main {
    public static void main(String[] args) {

        DOg dog = new DOg();
        dog.setName("Rex");

        Cat cat = new Cat();
        cat.setName("Kitty");

        System.out.println(dog.getName());
        System.out.println(cat.getName());
        System.out.println(dog.speak());
    }
}