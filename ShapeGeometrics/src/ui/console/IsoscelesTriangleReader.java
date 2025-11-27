package ui.console;

import shape.Shape;
import shape.ShapeFactory;

public class IsoscelesTriangleReader implements ShapeReader {
	/**
	 * Ana Beatriz Coelho de Araujo
	 * RA: 2778076
	 */

    private static final String MESSAGE_A = """
        Criar Triângulo Isósceles
        Lado igual: """;

    private static final String MESSAGE_B = "Base: ";

    @Override
    public Shape readNewShape() {
        float sideA = AbstractShapeReader.inputMessage(MESSAGE_A);
        float base  = AbstractShapeReader.inputMessage(MESSAGE_B);
        return ShapeFactory.createIsoscelesTriangle(sideA, base);
    }
}
