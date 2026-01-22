package Week12Workshop;
import java.util.ArrayList;

public class numbers
{
    public static void main(String[] args)
    {
        ArrayList<Integer> num=new ArrayList<>();
        num.add(10);
        num.add(20);
        num.add(30);
        num.add(40);
        System.out.println("Numbers are:");
        System.out.println(num);
        int sum=num.get(0)+num.get(1)+num.get(2)+num.get(3);
        System.out.println("Sum of numbers is:"+sum);
    }
    
}