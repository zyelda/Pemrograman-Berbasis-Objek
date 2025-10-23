public class Dog extends Animal implements Swimmable{
    public Dog(String nama){
        super(nama);
    }

    @Override
    public void makeSound(){
        System.out.println("This animal sound is woof...");
    }

    @Override
    public void eat(){
        System.out.println("This anime eat Meat...");
    }

    public void swim(){
        System.out.println("This animal can Swim...");
    }
}
