package shape;

public class IsoscelesTriangle extends Triangle {

    public IsoscelesTriangle(float sideA, float sideB) {
        super(sideA, sideA, sideB);
        validateIsosceles();
    }

    private void validateIsosceles() {
        if (!(getSideA() == getSideB() || getSideA() == getSideC() || getSideB() == getSideC())) {
            throw new RuntimeException("Triângulo isósceles inválido!");
        }
    }

    @Override
    public String toString() {
        return String.format("IsoscelesTriangle { Side A: %f, Side B: %f, Side C: %f }", 
            getSideA(), getSideB(), getSideC());
    }

    @Override
    public IsoscelesTriangle clone() {
        return (IsoscelesTriangle) super.clone();
    }
}
