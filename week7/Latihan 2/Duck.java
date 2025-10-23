public class Duck extends Animal implements Flyable, Swimmable{
    public Duck(String name){
        super(name);
    }

    @Override
    public void makeSound(){
        System.out.println("This animal sound is wek-wek...");
    }

    @Override
    public void eat(){
        System.out.println("This anime eat Pakan bebek (ndak tau bahasa inggrisnya)...");
    }

    public void fly(){
        System.out.println("This animal can Fly...");
    }

    public void swim(){
        System.out.println("This animal can Swim...");
    }
}
