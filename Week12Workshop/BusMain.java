package Week12Workshop;
public class BusMain
{
    public static void main(String[] args)
    {
      BusCompany bc=new BusCompany();
      Bus b1=new Bus("A-1","Red","Kathmandu-Dhading","Hari",600,true); 
      Bus b2=new Bus("B-2","Blue","Kathmandu-Saptari","Shyam",700,true); 
      Bus b3=new Bus("C-3","Yellow","Itahari-Pokhara","Radha",400,true); 
      Bus b4=new Bus("D-4","Pink","Lamjung-Lalitpur","Krishna",900,true); 
      bc.addBus(b1);
      bc.addBus(b2);
      bc.addBus(b3);
      bc.addBus(b4);
      System.out.println("Info of all Buses");
      bc.displayInfo();
      System.out.println("Info of all buses  where price > 500");
      bc.displayByRate();
      System.out.println("Info of all buses where colour is either blue or red");
      bc.displayByColour();
      bc.removeBus(5);
    }
}