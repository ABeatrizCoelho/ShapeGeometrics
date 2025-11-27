package ui.menu;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.JsonSyntaxException;

import shape.Shape;

public class ShapeJsonFileReader {
	
	private final
	Gson gson = new Gson();
	
	private final 
	File file;
	
	public ShapeJsonFileReader (File file) {
		this.file = file;
	}
	
	public ShapeJsonFileReader(String filename) {
		this(new File(filename));
	}
	
	public List<Shape> readAll() 
			throws IOException, JsonSyntaxException, ClassNotFoundException {
		try(BufferedReader reader = new BufferedReader(new FileReader(file))){
			List<Shape> shapes = new ArrayList<Shape>();
			String line;
			
			while ((line = reader.readLine()) != null) {
				String className = line.substring(0,line.indexOf('{'));
				String json = line.substring(line.indexOf('{'));
				Shape shape = (Shape) gson.fromJson(json, Class.forName(className));
				shapes.add(shape);
			}
			
			return shapes;
			
			
		}
		
		
	}
	
	

}
