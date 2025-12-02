package Day_12;

public class Box {
	
	double width,hieght,depth;
	
	Box()								//1
	{
		/*
		width=0;
		hieght=0;
		width=0;
		*/
		
		width=hieght=depth=0;
	
		
	}
	
	Box(double w, double h, double d)		//2
	{
		width=w;
		hieght=h;
		depth=d;
	}
	
	Box(double len)							//3
	{
		width=hieght=depth=len;
	}
	
	double volumn()
	{
		return(width * hieght * depth);
	}

}
