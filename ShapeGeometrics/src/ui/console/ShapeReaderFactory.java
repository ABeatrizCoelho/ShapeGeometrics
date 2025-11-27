package ui.console;

import shape.ShapeFactory.ShapeType;

public class ShapeReaderFactory {
	/**
	 * Ana Beatriz Coelho de Araujo
	 * RA: 2778076
	 */

    private ShapeReaderFactory() {
    }

    public static ShapeReader create(ShapeType type) {
        return switch (type) {
            case CIRCLE -> new CircleReader();
            case ELIPSE -> new ElipseReader();
            case RECTANGLE -> new RectangleReader();
            case SQUARE -> new SquareReader();
            case EQUILATERAL_TRIANGLE -> new EquilateralTriangleReader();
            case ISOSCELES_TRIANGLE -> new IsoscelesTriangleReader();
            case TRIANGLE -> new TriangleReader();
            case HEXAGON -> new HexagonReader();
            case ISOSCELES_TRAPEZOID -> new IsoscelesTrapezoidReader();
            default -> throw new UnsupportedOperationException("Reader não suportado para: " + type);
        };
    }
}
