package OOP_inheritance;

public class TestCar {

	public static void main(String[] args) {
		
		
		BMW b = new BMW();
		b.stop();//inherited
		b.refuel();//inherited
		b.start();//overridden
		b.autoParking();//individual
		b.engine();
		BMW.billing();
		b.power();
		
		
		System.out.println("----------");
		
		Audi au = new Audi();
		
		au.start();
		au.stop();
		au.refuel();
		au.theftsaftey();
		au.power();
		Audi.billing();
		Audi.abs();
		
		System.out.println("---------");
		
		
		
		Car c = new Car();
		c.start();
		c.stop();
		c.refuel();
		c.engine();
	
		
		
		System.out.println("-------------");
		
		//Top / up casting
		Car c1 = new BMW();   //child class object can be referred by parent class reference type
		c1.start();
		c1.stop();
		c1.refuel();
		c1.engine();
		
		//child class object can be referred by grand parent class reference type
		Vehicle v = new BMW();
		v.engine();
		
		//down casting	:parent class object can be referred by can be referred by child class reference 	
		//BMW b1 = (BMW) new Car();   //classcast exception
		
	
		
		

	}

	
}
