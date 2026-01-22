package Week12Tutorial;

import java.util.*;
public class Tutorial
{
   public static void main(String[] args) 
   {
    ArrayList<Integer> arrlist=new ArrayList<>();
    //Checking if arraylist is empty
    System.out.println(arrlist.isEmpty());
    //Adding values in arraylist
    arrlist.add(60);
    arrlist.add(70);
    arrlist.add(80);
    System.out.println(arrlist.isEmpty());
    System.out.println(arrlist);
    //Adding value by index 
    arrlist.add(0,90);
    System.out.println(arrlist);
    //Removing an element (index)
    arrlist.remove(0);
    System.out.println(arrlist);
    //accessing an element from arraylist
    System.out.println(arrlist.get(0));
    //setting a new value
    arrlist.set(0,95);
    System.out.println(arrlist);
    //check if an element is in a arraylist
    System.out.println(arrlist.contains(95));
    //Gives the index of element if present in an arraylist If the element isnt present it returns -1
    System.out.println(arrlist.indexOf(90));
    //Length or Size of an arraylist
    System.out.println(arrlist.size()) ; 
    //Traversing an arraylist(Accessing all the elements in arraylist)
    //arr represents (variable)each element in arraylist named arrlist
    for(int arr:arrlist)
    {
       System.out.println(arr); 
    }
    
    //Using iterator for Tranversing
    Iterator<Integer> itr= arrlist.iterator();
    while(itr.hasNext())
    {
     int mrk=itr.next();
     System.out.println(mrk);
     if(mrk==95)
     {
         itr.remove();
     }
    }
    System.out.println(arrlist);
}
}
