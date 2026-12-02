import java.util.Scanner;
import java.util.Random;
public class Taxi {
	static Location[]locations;
	static Driver[ ]drivers;
	static Passenger[]passengers;
	static Scanner sc=new Scanner(System.in);

	public static void main(String[] args) {
		System.out.println("=======================");
		System.out.println("    Welcom to Taxi     ");
		System.out.println("=======================");
		locations=new Location[] {
				new Location(0,0," Azadi square"),
				new Location(8,12,"Tajrish"),
				new Location(6,7,"Vanak"),
				new Location(5,4,"Valiasr"),
				new Location(12,9,"Heravi square"),
				new Location(15,6,"Narmak"),
				new Location(1,3,"Sadeghie"),
				new Location(10, 8, "Tehranpars"),
				new Location(9, 7, "Haft Hoz"),
				new Location(2, 6, "Sadr"),
				new Location(7, 3, "Mirdamad"),
				new Location(8, 11, "Pirouzi"),
				new Location(0, 4, "Sa'adat Abad"),
				new Location(6, 12, "Resalat"),
		};
		drivers=new Driver[] {
			new Driver("Ali Davoodi","09121234567",4),
			new Driver("Reza Mosavi ","09351234567",5),
			new Driver("Shahrokh Kamali","09031234567",3),
			new Driver(" Arash Rzaii","09191234567",2),
			
		};
		passengers=new Passenger[]
				{
					new Passenger("Sara Rezvani",100000,0),
					new Passenger("Javid Zamani",40000,1),
					new Passenger("Bahar Hemati", 350000,3),
					new Passenger("Mohamad Slami",40000,2),
					new Passenger("Arshia sadeghi",0,0)
				
				};
		
		
		boolean running=true;
		while(running) {
			Menu();
			int choice=sc.nextInt();
		switch(choice)
		{
		case(1):
			requestRide();
		    break;
		case(2):
			wallet();
		    break;
		case(3):
		    Showdrivers();
		    break;
		case(4):
			ShowPassenger();
		    break;
		case(5):
			ShowLocations();
		    break;
		case(6):
			running=false;
		    System.out.println("Have a nice day");
			break;
			
		default:
			System.out.print("Invalid choice");
		
		}
		
		}	 
		
		
		
		

	}
	static void Menu()
	{
		System.out.println("===========MENU============");
		System.out.println("1.Request new car");
		System.out.println("2.My wallet");
		System.out.println("3.Show drivers nearby");
		System.out.println("4.Passengers nearby");
		System.out.println("5.Show locations");
		System.out.println("6.Exit");
		System.out.println("Your choice: ");
		
	}
	static void requestRide()
	{
		System.out.println("===========Chosing passenger============");
		for(int i=0;i<passengers.length;i++)
		{
			System.out.println((i+1)+". "+passengers[i].name);
		}
		System.out.println("number of the passenger: ");
		int index3=sc.nextInt()-1;
		if(index3<0||index3>=passengers.length)
		{
			System.out.println("Invalid name. You have to login first");
			return;
		}
		System.out.println("===========Location============");
		showLocations();
		System.out.println("number of your location: ");
		int index=sc.nextInt()-1;
		System.out.println("number of your destination : ");
		int index2=sc.nextInt()-1;
		if(index<0||index>locations.length||index2<0||index2>locations.length)
		{
			System.out.println("The location is invalid");
			return;
		}
		if(index==index2)
		{
			System.out.println("The location and destination can't be the same place");
			return;
		}
		Passenger passenger=passengers[index3];
		Request request=new Request(passenger,locations[index],locations[index2]);
		System.out.println("===========Details============");
		System.out.println("passenger: "+passenger.name);
		request.print();
		System.out.println("Finding the driver.....");
		Driver assigned=null;
		for (Driver driver:drivers)
		{
			System.out.println("calling "+driver.name+"....");
			if(driver.acceptRide(request))
			{
				assigned=driver;
				break;
			}
		}
		if(assigned==null)
		{
			System.out.println("Please try again we couldn't find a driver");
			return;
		}
		request.Verify();
		assigned.giveRate();
	}
	static void showLocations()
	{
		System.out.println("===========Location Lists============");
		for (int i=0;i<locations.length;i++)
		{
			System.out.println((i+1)+"."+locations[i].name);
		}
	}
	static void wallet()
	{
	    System.out.println("===========Choose Passenger============");
	    for(int i=0; i<passengers.length; i++)
	        System.out.println((i+1)+". "+passengers[i].name);
	    int idx = sc.nextInt()-1;
	    
	    Passenger p = passengers[idx];
	    p.showAccount();
	    System.out.println("Add money? (1=yes, 0=no)");
	    int ans = sc.nextInt();
	    if(ans == 1) {
	        System.out.println("Amount: ");
	        double amount = sc.nextDouble();
	        p.addMoney(amount);
	    }
		
	}
	static void Showdrivers()
	{
		System.out.println("===========Show drivers nearby============");
		for(Driver d:drivers) {
			d.print();
		}
	}
	static void ShowPassenger()
	{
		System.out.println("===========Show Passengers ============");
		for(Passenger p:passengers) {
			p.print();
		}
	}
	static void ShowLocations()
	{
		System.out.println("===========Show locations============");
		for (int i=0;i<locations.length;i++) {
			System.out.println((i+1)+"."+locations[i].name);
		}
	}

}
class Location{
	String name;
	double x;
	double y;
	
	public Location(double x,double y,String name)
	{
		this.name=name;
		this.x=x;
		this.y=y;
	}
	public double distance(Location other)
	{
		double dx=this.x-other.x;
		double dy=this.y-other.y;
		return Math.sqrt(dx*dx+dy*dy);
	}
}
class Driver
{
	String name;
	boolean Available;
	String  number;
	Random random;
	int totalRating;
	int ratingCount;
	
	public Driver(String name,String number,int totalRating) 
	{
		this.name=name;
		this.number=number;
		this.Available=true;
		this.totalRating=totalRating;
		this.ratingCount=0;
		this.random=new Random();
	}
	public boolean acceptRide(Request request)
	{
	if (!Available)
	{
		System.out.println(name+ " is currently not available");
		return false;
	}
	double chance =random.nextDouble();
	if (chance<=0.70)
	{
		Available=false;
		System.out.println(name +" Accepted the request");
		return true;
	}
	else
	{
		System.out.println(name+" didn't accept the request");
		return false;
	}
	}
	public void print()
	{
		System.out.println("name:"+name+" ,with phone number of "+number+" , total rating : "+totalRating+(Available ? " is available" : " is not available"));
	}
	public void giveRate()
	{
		System.out.println("please rate our driver scale from 1 to 5");
		Scanner sc=new Scanner(System.in);
		int AnswerRate=sc.nextInt();
		if (AnswerRate < 1 || AnswerRate > 5) {
	            System.out.println("Invalid rating!");
	      }
		totalRating+=AnswerRate;
		ratingCount++;
		System.out.println("Thanks for your corporation! >.<");
		
		
	}
	
}
class Passenger
{
	Acount a=new Acount();
	String name;
	double acount;
	int TotalRides=0;
	public Passenger(String name,double acount,int TotalRide)
	{
		this.name=name;
		this.acount=acount;
		this.TotalRides=TotalRide;
		
	}
	public Passenger()
	{
		
	}
    public void addMoney(double amount) {
        acount += amount;
        System.out.println("Now you have " + acount + " Toman");
    }
    
    public void showAccount() {
        System.out.println(name + "'s balance: " + acount + " Toman");
    }
	
	public boolean pay(double amount)
	{
		if(acount>=amount)
		{
			acount-=amount;
			TotalRides++;
			System.out.printf("the price %f was succesfully paid",amount);
			System.out.println("");
			System.out.println("Please wait for the car to arrive");
			return true;
		}
		else
		{
			System.out.println(" you don't have enough money in your account");
			System.out.println(" you need "+(amount-acount)+" toman more money");
			System.out.println("If you want to increase your acount please write the number \"1\" ");
			Scanner sc=new Scanner(System.in);
		    int answer= sc.nextInt();
		    if(answer==1)
		    {
		    	Acount a=new Acount();
		    	a.AddMoney(acount);		
		    			
		    }
			return false;
		}
	}
	public void print()
	{
		System.out.println(name);
	}
}
class Acount
{
	
	double amount;
	double added;
	
	public void AddMoney(double acount)
	{
		System.out.println("write the amount you want to add");
		Scanner sc=new Scanner(System.in);
		 added=sc.nextDouble();
		double WAcount=acount+added;
		System.out.println("Now you have "+WAcount+" Toman in wallet");
		if (WAcount<acount)
		{
		Passenger p=new Passenger();
		p.pay(WAcount); 
		}
		else
		{
			
			
			System.out.printf("the price was succesfully paid");
			System.out.println("");
			System.out.println("Please wait for the car to arrive....");
			System.out.println(WAcount);
		}
		
		
	}

	
}
class Request
{
	Passenger passenger;
	Location origin;
	Location destination;
	double distance;
	double fare;
	
	public Request(Passenger passenger,Location origin,Location destination)
	{
		this.passenger=passenger;
		this.origin=origin;
		this.destination=destination;
		this.distance=origin.distance(destination);
		this.fare=distance*20000;
	}
 void print()
	{
		System.out.println("Current location: "+origin.name);
		System.out.println("Destination: "+destination.name);
		System.out.println("Distance: "+distance+ " Km");
		System.out.println("Fare: "+fare+" Toman");
	}
	public double Verify()
	{
		System.out.println("If you are sure please write \\1\\ to accpet");
		Scanner sc=new Scanner(System.in);
		int answer=sc.nextInt();
		   if(answer == 1) {
		        passenger.pay(fare);
		    }
		    return passenger.acount;
		
		
		
		
	}
}

