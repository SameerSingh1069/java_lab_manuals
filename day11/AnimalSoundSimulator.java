package day11;

class Animal {

    void sound() {
        System.out.println("Animals make sounds.");
    }
}

class Dog extends Animal {

    @Override
    void sound() {
        System.out.println("Dog says Woof Woof.");
    }
}

class Cat extends Animal {

    @Override
    void sound() {
        System.out.println("Cat says Meow.");
    }
}

class Cow extends Animal {

    @Override
    void sound() {
        System.out.println("Cow says Moo.");
    }
}

public class AnimalSoundSimulator {

    public static void main(String[] args) {

        Animal a1 = new Dog();
        Animal a2 = new Cat();
        Animal a3 = new Cow();

        a1.sound();
        a2.sound();
        a3.sound();
    }
}