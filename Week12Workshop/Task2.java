package Week12Workshop;
import java.util.ArrayList;
import java.util.*;

public class Task2
{
    public static void main(String[] args)
    {
        ArrayList<String> names=new ArrayList<>();
        ArrayList<Integer> numbers=new ArrayList<>();
        names.add("Biraj");
        names.add("Hari");
        names.add("Rita");
        names.add("Ram");
        names.add("Gita");
        names.add("Pawan");
        numbers.add(1);
        numbers.add(2);
        numbers.add(3);
        numbers.add(4);
        System.out.println("Using For each loop");
        for(int num:numbers)
        {
        System.out.print(num+"\t");
        }
           System.out.println("\n");
        for(String name:names)
        {
        System.out.print(name+"\t");
        }
        
        System.out.println("Using Iterator Interface");
        Iterator<Integer> itr1=numbers.iterator();
        System.out.print("\n");
        while(itr1.hasNext())
        {
        int n=itr1.next();
        System.out.print(n+"\t");
        }
        
         Iterator<String> itr2=names.iterator();
        System.out.println("\n");
        while(itr2.hasNext())
        {
        String n1=itr2.next();
        System.out.print(n1+"\t");
        }
        names.remove(2);
        System.out.println("Size of names is: "+names.size());
        System.out.println("Size of numbers is: "+names.size());
        numbers.clear();
        System.out.println("Third element of names is: "+names.get(2));
        System.out.println("Fifth element of names is: "+names.get(4));
    }
}