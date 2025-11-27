package ui.console;

import shape.Shape;
import shape.ShapeFactory;

public class RectangleReader implements ShapeReader {
	/**
	 * Ana Beatriz Coelho de Araujo
	 * RA: 2778076
	 */



    private final String MESSAGE = """
        Criar Retângulo
        Largura: """;

    private final String SECOND_MESSAGE = "Altura: ";


    @Override
    public Shape readNewShape() {
        float width = AbstractShapeReader.inputMessage(MESSAGE);
        float height = AbstractShapeReader.inputMessage(SECOND_MESSAGE);
        return ShapeFactory.createRectangle(width, height);
    }

}
