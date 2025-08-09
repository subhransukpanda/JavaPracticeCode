package classandobjectsconcepts;

import java.util.ArrayList;
import java.util.Arrays;

public class Device {

	public ArrayList<String> getDeviceList(String empName) {

		System.out.println("getting device List for Employee : " + empName);
		empName = empName.trim().toLowerCase();
		ArrayList<String> deviceList = new ArrayList<String>();
		switch (empName) {
		case "mukesh":
			deviceList.add("Mac Book Pro");
			deviceList.add("Apple Mouse");
			deviceList.add("Airtel SIM");
			deviceList.add("Samsung");
			break;
		case "reena":
			deviceList.add("IPhone");
			deviceList.add("Key board");
			break;
		case "naveen":
			deviceList.add("JIO SIM");
			deviceList.add("Lenovo PRO");
			deviceList.add("MicroTek mouse");
			break;
		default:
			System.out.println("Plese pass the right Employee...Employee not found " + empName);
			break;
		}
		
		return deviceList;

	}

	public static void main(String[] args) {

		Device obj = new Device();
		ArrayList<String> devList = obj.getDeviceList("JOHN");
		System.out.println(devList);

		System.out.println("Total number of Device: " + devList.size());
		
		

	}

}
