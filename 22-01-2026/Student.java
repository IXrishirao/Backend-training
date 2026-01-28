import java.util.*;
public class Student {
    private int id;
    private String name;
    private int marks;
 
    public Student(int id,String name,int marks){
        this.id=id;
        this.name=name;
        this.marks=marks;
    }
    public int getID(){
        return id;
    }
    public String getName(){
        return name;
    }
    public int getMarks(){
        return marks;
    }
    public void setId(int id){
        this.id=id;
    }
     public void setName(String name){
        this.name=name;
    }
     public void setMarks(int marks){
        this.marks=marks;
    }
    public boolean isPassed(){
        if(marks>=40){
            return true;
        }
        else{
            return false;
        }
    }
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter id ");
        int id=sc.nextInt();
        System.out.println("Enter name");
        String name=sc.next();
        System.out.println("Enter marks");
        int marks=sc.nextInt();
        Student s=new Student(id,name,marks);
        

        System.out.println("Passed "+s.isPassed());
 
    }
}