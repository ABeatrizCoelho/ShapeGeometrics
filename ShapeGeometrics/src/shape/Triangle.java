package shape;

import java.util.Objects;

import util.Validator;

public class Triangle extends AbstractShape {
    private float sideA;
    private float sideB;
    private float sideC;

    public Triangle(float a, float b, float c) {
        
    	super();
        this.setSideA(a);
        this.setSideB(b);
        this.setSideC(c);
        
        validateTriangle(this.sideA, this.sideB, this.sideC);
    }
    
	@Override
	public Triangle clone() {
	    try {
	        return (Triangle) super.clone();
	    } catch (CloneNotSupportedException e) {
	        e.printStackTrace(); 
	    }
	    return null;
	}

	@Override
	public int hashCode() {
	    return Objects.hash(
	        getClass(),
	        Float.floatToIntBits(sideA),
	        Float.floatToIntBits(sideB),
	        Float.floatToIntBits(sideC)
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
		Triangle other = (Triangle) obj;
		return Float.floatToIntBits(sideA) == Float.floatToIntBits(other.sideA)
				&& Float.floatToIntBits(sideB) == Float.floatToIntBits(other.sideB)
				&& Float.floatToIntBits(sideC) == Float.floatToIntBits(other.sideC);
	}

	public float getSideA() {
		return sideA;
	}


	public void setSideA(float value) {
		Validator.absolute(value);
		this.sideA = value;
	}


	public float getSideB() {
		return sideB;
	}


	public void setSideB(float value) {
		Validator.absolute(value);
		this.sideB = value;
	}


	public float getSideC() {
		return sideC;
	}


	public void setSideC(float value) {
		Validator.absolute(value);
		this.sideC = value;
	}
	
    public void validateTriangle(float a, float b, float c) {
        if (a + b <= c || a + c <= b || b + c <= a) {
            throw new RuntimeException("Triangulo inválido! ");
        }
    }
    
    public float SemiPerimeter() {
        return (sideA + sideB + sideC) / 2;
    }

    @Override
    public float area() {
        float semiPerimeter = SemiPerimeter();
        return (float)(Math.sqrt(semiPerimeter * ((semiPerimeter - sideA) * (semiPerimeter - sideB) * (semiPerimeter - sideC))));
    }

    @Override
    public float perimeter() {
        return sideA + sideB + sideC;
    }
    
	
	@Override
	public String toString() {
	    return String.format(
	        "Triangle{ Side A: %f, Side B: %f, Side C: %f}", sideA, sideB, sideC);
	}

}
