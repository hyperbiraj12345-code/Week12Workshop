package Week12Tutorial;
import java.util.ArrayList;
public class StudentApp
{
 public static void main(String[] args)
 {
     ArrayList<Student> Students =new ArrayList<>();
     Students.add(new Student(101,"Biraj",50));
     Students.add(new Student(102,"Hari",60));
     Students.add(new Student(103,"Shyam",70));
     System.out.println(Students.get(0));
     
 for(Student stu : Students)
 {
   System.out.println(stu);  
 }
}
}