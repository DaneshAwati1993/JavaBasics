package Day_15;

class Bank
{
	double ROI()
	{
		return 0;
	}
}

class ICICI extends Bank
{
	double ROI()
	{
		return 10.5;
	}
}

class SBI extends Bank
{
	double ROI()
	{
		return 11.5;
	}
}




public class OverRiding {

	public static void main(String[] args) {


		ICICI ic=new ICICI();
		System.out.println(ic.ROI());

		SBI sbi=new SBI();
		System.out.println(sbi.ROI());

	}

}
