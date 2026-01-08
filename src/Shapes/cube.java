package Shapes;

import java.util.Scanner;

public class cube extends Shape {

	double length,breadth,height;
	
	public cube() {
		                                                                                         
		shapetype ="cube";
	}
	@Override
	public void getinput() {
		Scanner sc =new Scanner(System.in);
		getshapeID();
		p.println("Enter the length");
		length =sc.nextDouble();
		p.println("Enter the breadth");
		breadth =sc.nextDouble();
		p.println("Enter the height");
		height =sc.nextDouble();
		calculateArea();
	}

	@Override
	public void calculateArea() {
	
		surface =2*(length*breadth + breadth*height);
	}

	@Override
	public String toString() {
		
		String out =String.format("%-10s %-10s %-10.2f length: %-10.2f breadth: %-10f height: %-10f",
				shapetype,shapeID,surface,length,breadth,height);
		return out;
		
		
	}

	@Override
	public String toCSVString() {
		String out =String.format("%s ,%s ,%f,%f,%f,%f",shapetype,shapeID,surface,length,breadth,height);
		return out;
	}
	
	public void deserialize(String csv)
	{
		super.deserialize(csv);
		String tokens[] =csv.split(",");
		length =Double.parseDouble(tokens[3]);
		breadth =Double.parseDouble(tokens[4]);
		height =Double.parseDouble(tokens[5]);
		tokens =null;
	}
}
