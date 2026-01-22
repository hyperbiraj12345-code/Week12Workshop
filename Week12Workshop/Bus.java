package Week12Workshop;
public class Bus
{
private String numberPlate;
private String colour;
private String route;
private String customerName;
private boolean availableStatus;
private int rate;
//Constructor
public Bus(String numberPlate,String colour,String route,String customerName,int rate,boolean availableStatus) 
{
  this.numberPlate=numberPlate;
  this.colour=colour;
  this.route=route;
  this.customerName=customerName;
  this.rate=rate;
  this.availableStatus=availableStatus;
}

//setter and getter for numberPlate
public void setNumberPlate(String numberPlate)  
{
       this.numberPlate=numberPlate;
}

public String getNumberPLate()
{
    return this.numberPlate;
}

//setter and getter for colour
public void setColour(String colour)  
{
       this.colour=colour;
}

public String getColour()
{
    return this.colour;
}

//setter and getter for route
public void setRoute(String route)  
{
      this.route=route;
}

public String getRoute()
{
    return this.route;
}

//setter and getter for customerName
public void setCustomerName(String customerName)  
{
this.customerName=customerName;
}

public String getCustomerName()
{
    return this.customerName;
}

//setter and getter for rate
public void setRate(int rate)  
{
     this.rate=rate;
}

public int getRate()
{
    return this.rate;
}

//setter and getter for availableStatus
public void setAvailableStatus(boolean availableStatus)  
{
    this.availableStatus=availableStatus;
}

public boolean getAvailableStatus()
{
    return this.availableStatus;
}

public String toString()
{
    return"\nNumberPlate: "+this.numberPlate+"\nColour: "+this.colour+"\nRoute: "+this.route+"\nCustomerName"+this.customerName+"\nRate: "+this.rate+"\nAvailableStatus: "+this.availableStatus;
}
}