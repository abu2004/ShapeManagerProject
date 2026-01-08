package Shapes;

import java.io.PrintStream;
import java.util.Scanner;
public abstract class Shape {

	protected PrintStream p =  System.out;
	
	protected String shapetype;
	protected String shapeID;
	protected double surface;
	
	public abstract void getinput();
	public abstract void calculateArea();
	public abstract String toString();
	public abstract String toCSVString();
	
	public Shape()
	{
		shapeID ="undefined";
	}
	public Shape(String shapeID ,String shapetype)
	{
		this.shapeID =shapeID;
		this.shapetype =shapetype;
	}
	protected void getshapeID()
	{
		Scanner sc =new Scanner(System.in);
		p.println("Enter the shapeID:");
		shapeID =sc.nextLine();
	}
	public void deserialize(String csv)
	{
		String tokens[] =csv.split(",");
		shapetype =tokens[0];
		shapeID =tokens[1];
		surface =Double.parseDouble(tokens[2]);
		tokens =null;
	}
}
