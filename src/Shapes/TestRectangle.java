package Shapes;

import java.util.Scanner;

import Shapes.Shape;

public class TestRectangle extends Shape {

	double length,breadth;
	
	public TestRectangle()
	{
		shapetype ="Rectangle";
	}
	@Override
	public void getinput() {
	    getshapeID();
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter the length:");
		length =sc.nextDouble();
		p.println("Enter the breadth:");
		breadth=sc.nextDouble();
		calculateArea();
	}

	@Override
	public void calculateArea() {
		
		surface =length *breadth;
	}

	@Override
	public String toString() {
		
		String out =String.format("%-10s %-10s %-10.2f length: %-10.2f  breadth: %-10.2f",
				shapetype,shapeID,surface,length,breadth);
		return out;
	}

	@Override
	public String toCSVString() {
		String out =String.format("%s ,%s ,%f ,%f,%f",shapetype,shapeID,surface,length,breadth);
		return out;
	}
	public void deserialize(String csv)
	{
		super.deserialize(csv);
		String tokens[] =csv.split(",");
		length =Double.parseDouble(tokens[3]);
		breadth =Double.parseDouble(tokens[4]);
		tokens =null;
	}

}
