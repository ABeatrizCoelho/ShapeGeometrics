package shape;

public class ShapeFactory {

    static public enum ShapeType {
        ELIPSE, CIRCLE,
        RECTANGLE, SQUARE, RHOMBUS,
        TRIANGLE, EQUILATERAL_TRIANGLE, ISOSCELES_TRIANGLE, RIGHT_TRIANGLE,
        HEXAGON, PENTAGON, HEPTAGON, OCTAGON,
        TRAPZEIUM, ISOSCELES_TRAPEZOID, RIGHT_TRAPEZOID;

		public static ShapeType valueOf(int index) {
			return values()[index];
		}
    };

    static private final RuntimeException NOT_SUPPORTED = new RuntimeException("Operation not supported");

    private ShapeFactory() {
    }

    static public Shape create(String shapeName, float... args) {

        ShapeType shapeType = ShapeType.valueOf(shapeName.toUpperCase());

        return create(shapeType, args);
    }

    static public Shape create(ShapeType shapeType, float... args) {

        switch (shapeType) {

            case CIRCLE:
                return createCircle(args[0]);
            case ELIPSE:
                return createElipse(args[0], args[1]);
            case EQUILATERAL_TRIANGLE:
                return createEquilateralTriangle(args[0]);
            case HEPTAGON:
                throw NOT_SUPPORTED;
            case HEXAGON:
                return createHexagon(args[0]);
            case ISOSCELES_TRAPEZOID:
                return createIsoscelesTrapezoid(args[0], args[1], args[2]);
            case ISOSCELES_TRIANGLE:
                return createIsoscelesTriangle(args[0], args[1]);
            case OCTAGON:
                throw NOT_SUPPORTED;
            case PENTAGON:
                throw NOT_SUPPORTED;
            case RECTANGLE:
                return createRectangle(args[0], args[1]);
            case RHOMBUS:
                throw NOT_SUPPORTED;
            case RIGHT_TRAPEZOID:
                throw NOT_SUPPORTED;
            case RIGHT_TRIANGLE:
                throw NOT_SUPPORTED;
            case SQUARE:
                return createSquare(args[0]);
            case TRAPZEIUM:
                throw NOT_SUPPORTED;
            case TRIANGLE:
                return createTriangle(args[0], args[1], args[2]);

            default:
                throw NOT_SUPPORTED;
        }
    }

    static public Shape createElipse(float majorRadius, float minorRadius) {

        return new Elipse(majorRadius, minorRadius);
    }

    static public Shape createCircle(float radius) {

        return new Circle(radius);
    }

    static public Shape createRectangle(float width, float height) {

        return new Rectangle(width, height);
    }

    static public Shape createSquare(float width) {

        return new Square(width);
    }

    static public Shape createRhombus() {

        throw NOT_SUPPORTED;
    }

    static public Shape createTriangle(float sideA, float sideB, float sideC) {

        return new Triangle(sideA, sideB, sideC);
    }

    static public Shape createEquilateralTriangle(float side) {

        return new EquilateralTriangle(side);
    }

    static public Shape createIsoscelesTriangle(float sideA, float sideB) {

        return new IsoscelesTriangle(sideA, sideB);
    }

    static public Shape createRightTriangle() {
        throw NOT_SUPPORTED;
    }

    static public Shape createHexagon(float radius) {

        return new Hexagon(radius);
    }

    static public Shape createPentagon() {
        throw NOT_SUPPORTED;
    }

    static public Shape createHeptagon() {
        throw NOT_SUPPORTED;
    }

    static public Shape createOctagon() {
        throw NOT_SUPPORTED;
    }

    static public Shape createTrapezium() {
        throw NOT_SUPPORTED;
    }

    static public Shape createIsoscelesTrapezoid(float majorBase, float minorBase, float height) {
        return new IsoscelesTrapezoid(majorBase, minorBase, height);
    }

    static public Shape createRightTrapezoid() {
        throw NOT_SUPPORTED;
    }

}
