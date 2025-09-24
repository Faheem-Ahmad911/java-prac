abstract class Animal {
    abstract void sound();
    abstract void eat();
}

abstract class Dog extends Animal {
    void sound() {
        System.out.println("Bark");
    }
    // eat() left for subclasses
}

class Puppy extends Dog {
    void eat() {
        System.out.println("Drinks milk");
    }
    // void sound() {
    //     System.out.println("Bark");
    // }
    
}

public class main2 {
    public static void main(String[] args) {
        Animal a = new Puppy();
        a.sound();  // from Dog
        a.eat();    // from Puppy
    }
}
