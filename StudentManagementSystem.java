import java.util.Scanner;
import java.util.ArrayList;

//Student class
class Student{
    private int rollNo;
    private String name;
    private int age;
    private String course;
    
    //constructor
    Student(int rollNo,String name,int age,String course){
        this.rollNo = rollNo;
        this.name = name;
        this.age = age;
        this.course = course;
    }

    //getters
    public int getRollNo(){
        return rollNo;
    }

    public String getName(){
        return name;
    }

    public int getAge(){
        return age;
    }

    public String getCourse(){
        return course;
    }

     // Setters
    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    //method to display student details
    void display(){
        System.out.println("-----------------");
        System.out.println("Roll No:" + rollNo);
        System.out.println("Name   :" + name);
        System.out.println("Age    :" + age);
        System.out.println("Course :" + course);
        System.out.println("-----------------");
    }
}

public class StudentManagementSystem{
    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);


    //add student
    public static void addStudent(){
        System.out.print("Enter Roll No:");
        int rollNo = sc.nextInt();
        if(rollNo <= 0){
            System.out.println("Invalid Roll Number!");
            return;
        }
        sc.nextLine();

        //check duplicate roll number
        for(Student s : students){
            if(s.getRollNo() == rollNo){
                System.out.println("Roll Number already exists!");
                return;
            }
        }

        System.out.print("Enter Name:");
        String name = sc.nextLine();

        System.out.print("Enter Age:");
        int age = sc.nextInt();

        if(age <= 0){
            System.out.println("Invalid age!");
            return;
        }

        sc.nextLine();

        System.out.print("Enter Course:");
        String course = sc.nextLine();

        if(course.trim().isEmpty()){
            System.out.println("Course cannot be empty!");
            return;
        }

        
        students.add(new Student(rollNo,name , age, course));
        

        System.out.println("Student added successfully");
    }

    //view all student
    public static void viewStudents(){
        if(students.isEmpty()){
            System.out.println("No students found.");
            return;
        }

        System.out.println("\n---Student List---");
        for(Student s: students){
            s.display();
        }
        System.out.println("---------------------------------");
        System.out.println("Total Students: " + students.size());
    }

    

    //search student by roll number
    public static void searchStudent(){
        System.out.println("Enter Roll No to search:");
        int roll = sc.nextInt();

        for(Student s : students){
            if(s.getRollNo() == roll){
                System.out.println("Student found:");
                s.display();
                return;
            }
        }
        System.out.println("Student not found.");
    }

    //search student by name
    public static void searchByName(){
        sc.nextLine();
        System.out.print("Enter Name: ");        
        String name = sc.nextLine();

        boolean found = false;

        for(Student s : students){
            if(s.getName().equalsIgnoreCase(name)){
                s.display();
                found = true;;
            }
        }
        if(!found){
            System.out.println("Student not found.");
        }
        
    }

    //update student details
    public static void updateStudent(){
        System.out.println("Enter Roll No to update:");
        int roll = sc.nextInt();
        sc.nextLine();

        for(Student s: students){

            if(s.getRollNo() == roll){
                System.out.print("Enter new Name:");
                String newName = sc.nextLine();

                if(newName.trim().isEmpty()){
                    System.out.println("Name cannot be empty!");
                    return;
                }

                s.setName(newName);

                System.out.print("Enter new Age:");
                int age = sc.nextInt();

                if(age <= 0){
                    System.out.println("invalid age!");
                    return;
                }
                s.setAge(age);
                sc.nextLine();

                System.out.print("Enter new Course:");
                String course = sc.nextLine();

                if (course.trim().isEmpty()) {
                System.out.println("Course cannot be empty!");
                return;
                }

                s.setCourse(course);

                System.out.println("Student update successfully!");
                return;
            }
        }
        System.out.println("Student not found");
    }

    //delete student
    public static void deleteStudent(){
        System.out.println("Enter Roll No to delete: ");
        int roll = sc.nextInt();

        for(int i=0;i<students.size();i++){
            if(students.get(i).getRollNo() == roll){

                System.out.print("Are you sure? (Y/N):");
                char ch = sc.next().charAt(0);

                if(ch == 'Y' || ch == 'y'){
                    students.remove(i);
                    System.out.println("Student deleted successfully!");
                }else{
                    System.out.println("Delete cancelled.");
                }                
                return;
            }
        }
        System.out.println("Student not found.");
    }

    public static void main(String[] args){
        int choice;

        do{
            System.out.println("\n================================");
            System.out.println("   Student Management System   ");
            System.out.println("================================");
            System.out.println("1. Add Student");
            System.out.println("2. View Student");
            System.out.println("3. Search by Roll No");
            System.out.println("4. Search by Name");
            System.out.println("5. Update Student");
            System.out.println("6. Delete Student");
            System.out.println("7. Exit");
            System.out.println("================================");
            System.out.print("Enter your choice:");
            choice = sc.nextInt();


            switch(choice){
                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    searchStudent();
                    break;

                case 4:
                    searchByName();
                    break;
                
                case 5:
                    updateStudent();
                    break;
                
                case 6:
                    deleteStudent();
                    break;

                case 7:
                    System.out.println("Exiting program....");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
              
            }

        }while(choice != 7);
    }
}