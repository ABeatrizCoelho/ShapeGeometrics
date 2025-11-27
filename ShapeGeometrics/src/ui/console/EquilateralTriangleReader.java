package ui.console;

import shape.Shape;
import shape.ShapeFactory;

public class EquilateralTriangleReader implements ShapeReader {
	/**
	 * Ana Beatriz Coelho de Araujo
	 * RA: 2778076
	 */

    private static final String MESSAGE = """
        Criar Triângulo Equilátero
        Lado: """;

    @Override
    public Shape readNewShape() {
        float side = AbstractShapeReader.inputMessage(MESSAGE);
        return ShapeFactory.createEquilateralTriangle(side);
    }
}
