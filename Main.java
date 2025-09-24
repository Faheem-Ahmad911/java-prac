abstract class Animal{
    String name;
    Animal(String name){
        this.name=name;
        System.out.println("Animal created : "+this.name);
    }
    // these func are constriant function must be in the child class
    abstract void sound();
    abstract void eat();

    void sleep(){
        System.out.println(name + " is Sleeping");
    }
}
abstract class Dog extends Animal {
    Dog(String name){
        super(name);
    System.out.println("Dog Created :"+ this.name);
    }

    void sound(){
        System.out.println(name+"is Barking");
    }
    // eat function is not implemented so that the child class
    // must be abstract
}
class Puppy extends Animal{
    Puppy(String name){
       super(name);
       System.out.println("The name of puppy is "+this.name);
    }
    void eat(){
        System.out.println(name + " drinks milk ");
    }

    /* If we comment an abstract function that is neccessary demand of the abstract class then it is 
    not created means abstract function must be in the child class (constraints unction) */
    void sound(){
        System.out.println("Puppy Sounds bou");
}
}
public class Main{
    public static void main(String[] args){
        Animal a = new Puppy("jimmy");
        a.sound();
        a.eat();
        a.sleep();
    }
}