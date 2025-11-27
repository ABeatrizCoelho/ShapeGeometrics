package ui.console;


import shape.Shape;
import shape.ShapeFactory;


public class ElipseReader implements ShapeReader {

	/**
	 * Ana Beatriz Coelho de Araujo
	 * RA: 2778076
	 */

    private final String MESSAGE = """
        Criar Elipse
        Raio maior: """;

    private final String SECOND_MESSAGE = "Raio menor: ";

    @Override
    public Shape readNewShape() {
    	float majorRadius = AbstractShapeReader.inputMessage(MESSAGE);
    	float minorRadius = AbstractShapeReader.inputMessage(SECOND_MESSAGE);
    	return ShapeFactory.createElipse(majorRadius, minorRadius);
    }
}