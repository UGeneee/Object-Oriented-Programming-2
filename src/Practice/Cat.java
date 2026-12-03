package Practice;

class Animal { }

public class Cat extends Animal {
    public static void main(String[] args) {
        Animal a = new Cat();
        Cat c = (Cat) a;
    }
}
