package Week12Workshop;
import java.util.ArrayList;
public class StudentMain
{
    public static void main(String[] args)
    {
        int i,num=0;
    ArrayList<Student> Students=new ArrayList<>();
                              //Name,Group,Phone_Number
    Students.add(new Student("Ayush","L1N1",9876543210l));
    Students.add(new Student("Rahul","L1M1",9876543211l));
    Students.add(new Student("Gaurav","L1N2",9876543212l));
    for(Student stu:Students)
    {
    System.out.println(stu);
    }
    
    for(i=0;i<Students.size();i++)
    {
    if(Students.get(i).getName().equals("Gaurav"))
    {
    Students.remove(i);
    }
    }
    
    System.out.println("Arraylist after removing Gaurav");
    for(i=0;i<Students.size();i++)
    {
    System.out.println(Students.get(i));
    }
    
    for(i=0;i<Students.size();i++)
    {
    if(Students.get(i).getName().equals("Ayush"))
    {
       //
    }
    
    }
   
    Students.add(0,new Student("Aavaya","L1C1",9876543212l));
    for(i=0;i<Students.size();i++)
    {
    if(Students.get(i).getName().equals("Rahul"))
    {
        Students.get(i).setGroup("L1N2");
    }
    }
    
    System.out.println("Arraylist after adding Aavaya before Ayush and updating group of Rahul");
    
    for(i=0;i<Students.size();i++)
    {
    System.out.println(Students.get(i));
    }
    
    for(i=0;i<Students.size();i++)
    {
        if(Students.get(i).getName().equals("Ayush"))
        {
        Students.get(i).setName("Aayush");
        }
    }
    
    
    System.out.println("Arraylist after Changing name from Ayush to Aayush");
    for(i=0;i<Students.size();i++)
    {
    System.out.println(Students.get(i));
    }
    }
}