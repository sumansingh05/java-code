class Student{
    private int rollNo;
    private String Name;

    public int getRollNo(){
        return rollNo;
    }
    public void setRollNo(int rollNo){
        this.rollNo = rollNo;
    }
    public String getName(){
        return Name;
    }
    public void setName(String Name){
        this.Name = Name;
    }
}
public class Basic{
    public static void main(String[] args) {
        Student s = new Student();
        s.setRollNo(62);
        s.setName("Suman");

        System.out.println(s.getRollNo());
        System.out.println(s.getName());
    }
}