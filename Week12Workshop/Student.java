package Week12Workshop;
public class Student
{
private String name,group;
private long phone;
public Student(String name,String group,long phone)
{
   this.name=name;
   this.group=group;
   this.phone=phone;
}
//getter and setter for name
public void setName(String name)
{
    this.name=name;
}
public String getName()
{
    return this.name;
}

//getter and setter for group
public void setGroup(String group)
{
    this.group=group;
}
public String getGroup()
{
    return this.group;
}

//getter and setter for phone
public void setPhone(long phone)
{
    this.phone=phone;
}
public long getPhone()
{
    return this.phone;
}
public String toString()
{
return "\nName= "+this.name+"\nGroup= "+this.group+"\nPhone_No= "+this.phone;
}
}