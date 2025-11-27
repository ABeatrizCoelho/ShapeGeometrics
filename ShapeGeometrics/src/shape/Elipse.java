package shape;

import java.util.Objects;
import util.Validator;

public class Elipse extends AbstractShape {
    private float majorRadius; 
    private float minorRadius; 

    public Elipse(float majorRadius, float minorRadius) {
        super();
        this.setMajorRadius(majorRadius);
        this.setMinorRadius(minorRadius);
    }

    public float getMajorRadius() {
        return majorRadius;
    }

    public void setMajorRadius(float value) {
        Validator.absolute(value);
        this.majorRadius = value;
    }

    public float getMinorRadius() {
        return minorRadius;
    }

    public void setMinorRadius(float value) {
        Validator.absolute(value);
        this.minorRadius = value;
    }
	@Override
	public Elipse clone() {
	    try {
	        return (Elipse) super.clone();
	    } catch (CloneNotSupportedException e) {
	        e.printStackTrace(); 
	    }
	    return null;
	}

    @Override
    public float area() {
        return (float) (Math.PI * majorRadius * minorRadius);
    }

    @Override
    public float perimeter() {
        return (float) (Math.PI * (3*(majorRadius + minorRadius) - Math.sqrt((3*majorRadius + minorRadius)*(majorRadius + 3*minorRadius))));
    }

    @Override
    public int hashCode() {
        return Objects.hash(
            getClass(),
            Float.floatToIntBits(majorRadius),
            Float.floatToIntBits(minorRadius)
        );
    }

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Elipse other = (Elipse) obj;
		return Float.floatToIntBits(majorRadius) == Float.floatToIntBits(other.majorRadius)
				&& Float.floatToIntBits(minorRadius) == Float.floatToIntBits(other.minorRadius);
	}


	@Override
	public String toString() {
		return "Elipse [majorRadius= " + majorRadius + ", minorRadius= " + minorRadius + ", area()=" + area()
				+ ", perimeter()= " + perimeter() + "]";
	}
}
