package classandobjectsconcepts;

import java.util.Arrays;

public class DeviceUsingStaticArray {

	public String[] getDevices(String empName) {

		System.out.println("Getting devices for.. " + empName);
		String devices[] = new String[5];
		switch (empName.trim().toLowerCase()) {
		case "john":
			devices[0] = "MAC book pro";
			devices[1] = "Airtel SIM";
			devices[2] = "Aple Mouse";
            break;
		case "peter":
			devices[0] = "Leenovo yoga";
			devices[1] = "JIO SIM";
            break;
		case "alex":
			devices[0] = "HP Quantum";
			devices[1] = "Apple Mouse";
			break;
		default:
			System.out.println("Please pass right Employee..Employee not found.. " + empName);
			break;
		}

		return devices;

	}

	public static void main(String[] args) {
		
		DeviceUsingStaticArray obj = new DeviceUsingStaticArray();
		String empDevice[]= obj.getDevices("nancy");		
		System.out.println(Arrays.toString(empDevice));
		System.out.println("Total number of devices:  "+empDevice.length);

	}

}
