//example of method overloading
class MathOperation{
    int add(int a,int b){
        return a+b;
    }
    double add(double a,double b){
        return a+b;
    }
}
public class Main{
    public static void main(String[] args) {
        MathOperation obj = new MathOperation();
        System.out.println(obj.add(4, 6));
        System.out.println(obj.add(4.1, 5.9));
    }
}