package ui.console;

import shape.Shape;
import shape.ShapeFactory;

public class SquareReader implements ShapeReader {
	/**
	 * Ana Beatriz Coelho de Araujo
	 * RA: 2778076
	 */

    private static final String MESSAGE = """
        Criar Quadrado
        Lado: """;

    @Override
    public Shape readNewShape() {
        float side = AbstractShapeReader.inputMessage(MESSAGE);
        return ShapeFactory.createSquare(side);
    }
}
