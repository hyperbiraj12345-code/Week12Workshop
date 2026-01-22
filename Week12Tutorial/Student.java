package Week12Tutorial;
public class Student
{
 public int id;
 public String name;
 public double marks;
 public Student(int id,String name,double marks)
 {
   this.id=id;
   this.name=name;
   this.marks=marks;
 }
 
 @Override
 public String toString()
 {
     return "Student Details--->"+"\nStudent name:"+this.id+"\nStudent Name:"+this.name+"\nMarks:"+this.marks;
 }
}