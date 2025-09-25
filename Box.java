class Box
{
	double width;
	double length;
	double height;
	Box(double w,double l,double h)
	{
		width=w;
		length=l;
		height=h;
	}
	double volume()
	{
		double vol_box=(width*length*height);
		return vol_box;
	}
}
class Demo
{
	public static void main(String arg[])
	{
		Box b1=new Box(5,5,5);
		Box b2=new Box(10,10,10);
		System.out.println("Volume of box 1 is " + b1.volume());
		System.out.println("Volume of box 2 is " + b2.volume());
	}
}