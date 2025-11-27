package ui.console;

import shape.Shape;
import shape.ShapeFactory;

public class IsoscelesTrapezoidReader implements ShapeReader {
	/**
	 * Ana Beatriz Coelho de Araujo
	 * RA: 2778076
	 */

    private static final String MESSAGE_BASE_MAJOR = """
        Criar Trapézio Isósceles
        Base maior: """;

    private static final String MESSAGE_BASE_MINOR = "Base menor: ";
    private static final String MESSAGE_HEIGHT     = "Altura: ";

    @Override
    public Shape readNewShape() {
        float baseMajor = AbstractShapeReader.inputMessage(MESSAGE_BASE_MAJOR);
        float baseMinor = AbstractShapeReader.inputMessage(MESSAGE_BASE_MINOR);
        float height    = AbstractShapeReader.inputMessage(MESSAGE_HEIGHT);
        return ShapeFactory.createIsoscelesTrapezoid(baseMajor, baseMinor, height);
    }
}
