package Shapes;
import java.io.PrintStream;
import java.util.Scanner;

import Shapes.shapesmanager.shapetypes;
public class Menu {
	Scanner sc =new Scanner(System.in);
	PrintStream p =  System.out;
	shapesmanager sm =new shapesmanager();
	int n =0;
	
	private void str()
	{
		System.out.println("----SHAPES MANAGER PROJECT------");
	}
	private void  Displayshape()
	{
		int m =0;
		p.println("----SHAPE MENU----");
		while(m!=9)
		{
			p.println("1.SQUARE");
			p.println("2.RECTANGLE");
			p.println("3.CIRCLE");
			p.println("4.CUBE");
			p.println("9.EXIT");
			
			p.println("Enter your choice what you wish:");
			m =sc.nextInt();
			
			switch(m)
			{
			case 1:
				sm.Addshape(shapetypes.SQUARE);
				break;
			case 2:
				sm.Addshape(shapetypes.RECTANGLE);
				break;
			case 3:
				sm.Addshape(shapetypes.CIRCLE);
				break;
			case 4:
				sm.Addshape(shapetypes.CUBE);
				break;
			case 9:
				
				break;
			default:
				p.println("Enter the correct it doesnt have this number sorry "
						+ "can you try agin:+n");
				break;
			}
			
		}
	}
	public void DisplayMainMenu()
	{
	while(n!=9)
	{
		str();
		p.println("1.Add a shape-----");
		p.println("2.Delete a Shape--");
		p.println("3.List shape------");
		p.println("9.Delete----------");
		
		p.println("Enter your choice what you wish:");
		n =sc.nextInt();
		
		switch(n)
		{
		case 1:
			Displayshape();
			break;
		case 2:
			
			break;
		case 3:
			sm.ListShape();
			break;
		case 9:
			
			break;
		default:
			p.println("Enter the correct it doesnt have this number sorry "
					+ "can you try agin:+n");
			break;
		}
		
	}
}
}
