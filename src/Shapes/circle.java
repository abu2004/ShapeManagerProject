package Shapes;

import java.util.Scanner;

public class circle extends Shape {

	double radius;
	
	public circle()
	{
		shapetype ="circle";
	}
	
	public circle(String shapeID) { 
		
		super("Circle",shapeID);
	}
	@Override
	public void getinput() {
		Scanner sc =new Scanner(System.in);
		getshapeID();
		System.out.println("Enter the radius:");
		radius =sc.nextDouble();
		calculateArea();
	}

	@Override
	public void calculateArea() {
		
		surface =(22.0/7)*radius*radius;
	}

	@Override
	public String toString() {
		String out =String.format("%-10s %-10s %-10.2f radius: %-10.2f",
				shapetype,shapeID,surface,radius);
		return out;
	}

	@Override
	public String toCSVString() {
		String out =String.format("%s ,%s ,%f,%f",shapetype,shapeID,surface,radius);
		return out;
	}
	public void deserialize(String csv)
	{
		super.deserialize(csv);
		String tokens[] =csv.split(",");
		radius =Double.parseDouble(tokens[3]);
		tokens =null;
	}

}
