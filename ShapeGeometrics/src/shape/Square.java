package shape;

import java.util.Objects;

public class Square extends Rectangle {
   
    public Square(float width) {
        super(width, width);
    }
    

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Square other = (Square) obj;
        return Float.floatToIntBits(getWidth()) == Float.floatToIntBits(other.getWidth());
    }

    @Override
    public Square clone() {
        return (Square) super.clone();
    }

    @Override
    public void setWidth(float width) {
        super.setHeight(width);
        super.setWidth(width);
    }

    @Override
    public void setHeight(float width) {
        super.setWidth(width);
        super.setHeight(width);
    }

    @Override
    public String toString() {
        return String.format("Square { side: %f }", getWidth());
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            getClass(),
            Float.floatToIntBits(getWidth())
        );
    }


}
