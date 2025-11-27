package shape;

import java.util.Objects;

import util.Validator;

public class IsoscelesTrapezoid extends AbstractShape {
    private float majorBase; 
    private float minorBase; 
    private float height; 

    public IsoscelesTrapezoid(float majorBase, float minorBase, float height) {
    	super();
        this.setMajorBase(majorBase);
        this.setMinorBase(minorBase);
        this.setHeight(height);
    }
    
    @Override
	public float area() {
		return (float)(((majorBase + minorBase) * height)/2);
	}
    
	@Override
	public int hashCode() {
	    return Objects.hash(
	        getClass(),
	        Float.floatToIntBits(majorBase),
	        Float.floatToIntBits(minorBase),
	        Float.floatToIntBits(height)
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
		IsoscelesTrapezoid other = (IsoscelesTrapezoid) obj;
		return Float.floatToIntBits(height) == Float.floatToIntBits(other.height)
				&& Float.floatToIntBits(majorBase) == Float.floatToIntBits(other.majorBase)
				&& Float.floatToIntBits(minorBase) == Float.floatToIntBits(other.minorBase);
	}
    
	public float getMajorBase() {
		return majorBase;
	}

	public void setMajorBase(float value) {
		Validator.absolute(value);
		this.majorBase = value;
	}

	public float getMinorBase() {
		return minorBase;
	}

	public void setMinorBase(float value) {
		Validator.absolute(value);
		this.minorBase = value;
	}

	public float getHeight() {
		return height;
	}

	public void setHeight(float value) {
		Validator.absolute(value);
		this.height = value;
	}
    
	@Override
	public IsoscelesTrapezoid clone() {
	    try {
	        return (IsoscelesTrapezoid) super.clone();
	    } catch (CloneNotSupportedException e) {
	        e.printStackTrace(); 
	    }
	    return null;
	}

    
    public float X() {
    	return (float)((majorBase - minorBase) / 2);
    }
    
    public float CandD() {
    	float x = X();  	
    	return (float) (Math.sqrt((Math.pow(x, 2) + Math.pow(height, 2))));
    }

	

	@Override
	public float perimeter() {
		float c = CandD();
		return (float)(majorBase + minorBase + c + c);
	}

	@Override
	public String toString() {
	    return String.format(
	        "IsoscelesTrapezoid { B: %f, b: %f, h: %f }", majorBase, minorBase, height);
	}




}
