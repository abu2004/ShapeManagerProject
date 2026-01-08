package Shapes;
import java.util.*;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
public class shapesmanager {

	ArrayList<Shape> shapes =new ArrayList<Shape>();
	String shapesFilename ="C:/abu/shapes.txt";
	public enum shapetypes{
		SQUARE,RECTANGLE,CUBE,CIRCLE
		};
	
	public boolean Addshape(shapetypes shapetype)
	{
		Shape s =null;
		
		switch(shapetype)
		{
		case SQUARE:
			s =new Square();
			break;
		case RECTANGLE:
			s =new TestRectangle();
			break;
		case CUBE:
			s =new cube();
			break;
		case CIRCLE:
			s =new circle();
			break;	
		}
		s.getinput();
		shapes.add(s);
		AddShapeFile2(s);
		s =null;
		return true;
	}
	
	private void AddShapeFile2(Shape s)
	{
		FileWriter fw =null;
		try {
		fw =new FileWriter(shapesFilename,true);
		BufferedWriter bw =new BufferedWriter(fw);
		bw.write(s.toCSVString());
		bw.newLine();
		bw.close();
		fw.close();
	    }
		catch(Exception e)
		{
			System.out.println(e);
		}
		finally
		{
			 fw = null;
		}
	}
	
	public void ListShape()
	{
		System.out.println("List Of Shapes");
		for(Shape s:shapes)
		{
			System.out.println(s.toString());
		}
	}
	
	public shapesmanager()
	{
		boolean filefound =new File(shapesFilename).isFile();
		if(filefound)
		{
			FileReader f =null;
			try
			{
				f =new FileReader(shapesFilename);
				BufferedReader br =new BufferedReader(f);
				String buff;
				while((buff =br.readLine())!=null)
				{
					String tokens[] = buff.split(",");
					Shape s = null;
					switch(tokens[0].trim())
					{
					case "Square":
						s =new Square();
						break;
					case "Rectangle":
						s =new TestRectangle();
						break;
					case "circle":
						s =new circle();
						break;
					case "cube":
						s =new cube();
						break;
						
				default:
				    System.out.println("Unknown shape: " + tokens[0]);
				    continue;
					}
					if (s != null)
					{
					    s.deserialize(buff);
					    shapes.add(s);
					}

				}
				br =null;
				f.close();
				
				}
			catch(Exception e)
			{
				System.out.println(e);
			}
			
		}
	}
}
