class Animal{
    void sound(){
        System.out.println("Animal makes sound");
    }
}
class Dog extends Animal{
    void sound(){
        System.out.print("Dog barks");
    }    
}
public class Test {
    public static void main(String[] args){
        Animal obj = new Dog();
        obj.sound();
    }
        
}
