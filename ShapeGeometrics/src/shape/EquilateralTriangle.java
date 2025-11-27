package shape;

public class EquilateralTriangle extends Triangle {

    public EquilateralTriangle(float side) {
        super(side, side, side);
        validateEquilateral();
    }

    private void validateEquilateral() {
        if (!(getSideA() == getSideB() && getSideB() == getSideC())) {
            throw new RuntimeException("Triângulo equilátero inválido!");
        }
    }

    @Override
    public String toString() {
        return String.format("EquilateralTriangle { Side: %f }", getSideA());
    }

    @Override
    public EquilateralTriangle clone() {
        return (EquilateralTriangle) super.clone();
    }
}
