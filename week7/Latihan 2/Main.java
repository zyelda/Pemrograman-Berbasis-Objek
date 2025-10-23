public class Main{
    public static void main(String[] args) {
        Dog anying = new Dog("Alfin");
        Duck bebek = new Duck("Dimas");
        
        anying.makeSound();
        anying.eat();
        anying.swim();

        bebek.makeSound();
        bebek.eat();
        bebek.fly();
        bebek.swim();
    }
}