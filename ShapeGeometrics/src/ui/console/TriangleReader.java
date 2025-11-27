package ui.console;

import shape.Shape;
import shape.ShapeFactory;

public class TriangleReader implements ShapeReader {
	/**
	 * Ana Beatriz Coelho de Araujo
	 * RA: 2778076
	 */

    private static final String MESSAGE_A = """
        Criar Triângulo
        Lado A: """;

    private static final String MESSAGE_B = "Lado B: ";
    private static final String MESSAGE_C = "Lado C: ";

    @Override
    public Shape readNewShape() {
        float sideA = AbstractShapeReader.inputMessage(MESSAGE_A);
        float sideB = AbstractShapeReader.inputMessage(MESSAGE_B);
        float sideC = AbstractShapeReader.inputMessage(MESSAGE_C);
        return ShapeFactory.createTriangle(sideA, sideB, sideC);
    }
}
