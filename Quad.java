import java.util.Scanner;
class Quad
{
	double a;
	double b;
	double c;
	void input()
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter coefficients");
		a=sc.nextDouble();
		b=sc.nextDouble();
		c=sc.nextDouble();
	}
	void roots()
	{
		double d=(b*b)-(4*a*c);
		if(d>0){
			double root1= (-b+Math.sqrt(d))/(2*a);
			double root2 = (-b-Math.sqrt(d))/(2*a);
			System.out.println("Roots are real and distinct : " + root1 + "," + root2);
		}
		else if(d==0){
			double root1=-(b/(2*a));
			double root2=-(b/(2*a));
			System.out.println("Roots are equal : " + root1 + "," + root2);
		}
		else {
			double real=-b/(2*a);
			double image= Math.sqrt(-d)/(2*a);
			System.out.println("Roots are complex : " + real + "+i" + image + "," + real + "-i" + image);
		}
	}
}
class QuadRun
{
	public static void main(String arg[])
	{
		Quad q=new Quad();
		q.input();
		q.roots();
	}
}
			