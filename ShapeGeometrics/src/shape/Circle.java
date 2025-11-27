package shape;

public class Circle extends Elipse {

    public Circle(float radius) {
        super(radius, radius); 
    }

    public float getRadius() {
        return getMajorRadius(); 
    }

    public void setRadius(float radius) {
        setMajorRadius(radius);
        setMinorRadius(radius);
    }

    @Override
    public Circle clone() {
        return (Circle) super.clone();
    }


	@Override
	public int hashCode() {
		return super.hashCode();
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (!super.equals(obj))
			return false;
		if (getClass() != obj.getClass())
			return false;
		return true;
	}

	@Override
	public String toString() {
	    return String.format(
	        "Circle [radius= %.2f, area()= %.2f, perimeter()= %.2f]",
	        getRadius(), area(), perimeter()
	    );
	}

}
