package Inheritance;
class Animal{
    public int tuoi;
    public void ngu(){
        System.out.println("Animal dang ngu");
    }

    public void an(){
        System.out.println("Animal dang an");
    }
}
class Cat extends Animal{
    int tuoi = 5;
    @Override
    public void an(){
        System.out.println("Cat dang an ca");
    }
}
class Dog extends Animal{

}
public class Main {
    public static void main(String[] args) {
        Cat cat = new Cat();
        Dog dog = new Dog();
        cat.ngu();
        cat.an();
        System.out.println(cat.tuoi);
        dog.ngu();
        dog.an();
    }
}
