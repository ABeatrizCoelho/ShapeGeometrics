package ui.console;

import shape.Shape;
import shape.ShapeFactory;


public class CircleReader implements ShapeReader {

	/**
	 * Ana Beatriz Coelho de Araujo
	 * RA: 2778076
	 */
	
    private final String MESSAGE = """
        Criar Círculo
        raio: """;


    @Override
    public Shape readNewShape() {
        float radius = AbstractShapeReader.inputMessage(MESSAGE);
        return ShapeFactory.createCircle(radius);
    }


}

