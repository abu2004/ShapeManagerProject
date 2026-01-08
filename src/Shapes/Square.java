package Shapes;

import java.util.Scanner;

public class Square extends Shape {

	double sides;
	
	public Square()
	{
		shapetype ="Square";
	}
	@Override
	public void getinput() {
		Scanner sc =new Scanner(System.in);
		getshapeID();
		System.out.println("Enter the sides");
		sides =sc.nextDouble();
		calculateArea();
	}

	@Override
	public void calculateArea() {
		
		surface =sides * sides;
	}

	@Override
	public String toString() {
		
		String out =String.format("%-10s %-10s %-10.2f sides: %-10.2f",
				shapetype,shapeID,surface,sides);
		return out;
	}

	@Override
	public String toCSVString() {
		
		String out =String.format("%s ,%s ,%f,%f",shapetype,shapeID,surface,sides);
		return out;
	}

}
