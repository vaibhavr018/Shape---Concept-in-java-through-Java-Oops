package p1;


class Rectangle extends Shape{
	protected double width = 1.0;
	protected double length = 1.0;
	public Rectangle(){

	}
	//parameterized constructor
	public Rectangle(double width, double length){
		this.width = width;
		this.length = length;
	}
	public Rectangle(double width,double length,String color,boolean filled){
		super(color,filled);
		this.width = width;
		this.length = length;
	}
	public double getwidth(){
		return width;
	}
	public void setwidth(double width){
		this.width = width;
	}
	public void setlength(double length){
		this.length = length;
	}
	public double getlength(){
		return length;
	}
	@Override
	public double getArea(){
		return width*length;
	}
	@Override
	public double getPerimeter(){
		return 2 * (width+length);
	}
	@Override
	public String toString(){
		return "Rectangle[" + super.toString()
                + ", width=" + width
                + ", length=" + length + "]";
	}
}