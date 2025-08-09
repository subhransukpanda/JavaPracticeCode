package OOP_Abstraction;

public class TestHospital {

	public static void main(String[] args) {
		
		FortisHospital fh = new FortisHospital();
		
		fh.physioServices();
		fh.cardioServices();		
		fh.ENTServices();
		fh.nueroServices();
		fh.ortgoServices();
		fh.oncologyServices();
		fh.dentalServices();
		fh.gynoServices();
		fh.emergencyServices();
		fh.medicalInsurance();
		fh.medicalTrainging();
		System.out.println(USMedical.min_fee);
		USMedical.USPharmacy();
		fh.billing();
		
		
		//can not create the object of Interface-because methods in Interface are abstract in nature.(no business logic)
		
		//top casting--USMedical		
		USMedical us = new FortisHospital();
		us.physioServices();
		us.cardioServices();
		us.ENTServices();
		us.emergencyServices();
		
		//Top casting --UKMedical		
		UKMedical uk = new FortisHospital();
		uk.nueroServices();
		uk.ortgoServices();
		uk.emergencyServices();
		
		//Top sating --IndianMedical
		
		IndianMedical in = new FortisHospital();
		in.oncologyServices();
		in.dentalServices();
		in.gynoServices();
		in.emergencyServices();
		
		//downcasting
		
		
		
		
		
		 
		
		
		
		
		
	}

}
