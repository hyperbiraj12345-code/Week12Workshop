package Week12Workshop;
import java.util.*;

public class BusCompany 
{
     ArrayList<Bus> b=new ArrayList<>();
     public void addBus(Bus bus)
     {
        b.add(bus);
        System.out.println("Object of bus added successfully");
     }
     
     public void removeBus(int index)
     {
         if(index>=0 && index<b.size())
         {
            b.remove(index);
            System.out.println("Object of bus removed successfully");
         }
         else
         {
            System.out.println("Index invalid !!");
         }
        
     }
     
     public void displayInfo()
     {
         for(Bus bus:b)
         {
             System.out.println(bus);
         }
     }
     
     public void displayByRate()
     {
       for(Bus bus:b)
       {
           if(bus.getRate()>500)
           {
            System.out.println(bus);
           }
       }
     }
     
    public void displayByColour()
     {
       for(Bus bus:b)
       {
           if(bus.getColour().equalsIgnoreCase("Blue") || bus.getColour().equalsIgnoreCase("Red"))
           {
            System.out.println(bus);
           }
       }
     }
    }

