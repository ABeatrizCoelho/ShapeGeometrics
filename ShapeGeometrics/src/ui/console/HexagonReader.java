package ui.console;

import shape.Shape;
import shape.ShapeFactory;

public class HexagonReader implements ShapeReader {
	/**
	 * Ana Beatriz Coelho de Araujo
	 * RA: 2778076
	 */

    private static final String MESSAGE = """
        Criar Hexágono
        Raio: """;

    @Override
    public Shape readNewShape() {
        float radius = AbstractShapeReader.inputMessage(MESSAGE);
        return ShapeFactory.createHexagon(radius);
    }
}
