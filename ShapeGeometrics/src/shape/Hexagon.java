package shape;

import java.util.Objects;

import util.Validator;

public class Hexagon extends AbstractShape {
    private float radius; 

    public Hexagon(float radius) {
    	super();
        this.setRadius(radius);
    }
    
	@Override
	public Hexagon clone() {
	    try {
	        return (Hexagon) super.clone();
	    } catch (CloneNotSupportedException e) {
	        e.printStackTrace(); 
	    }
	    return null;
	}
	
	@Override
	public int hashCode() {
	    return Objects.hash(getClass(), Float.floatToIntBits(radius));
	}


	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Hexagon other = (Hexagon) obj;
		return Float.floatToIntBits(radius) == Float.floatToIntBits(other.radius);
	}


    public float getRadius() {
        return radius;
    }

    public void setRadius(float value) {
    	Validator.absolute(value);
        this.radius = value;
    }

    @Override
    public float area() {
        return (float)((3 * Math.sqrt(3) * Math.pow(radius, 2)) / 2);
    }

	@Override
	public float perimeter() {
		return (float)(radius * 6);
	}


	
	@Override
	public String toString() {
		return String.format("Hexagon { radius: %f}", radius);
	}


}
