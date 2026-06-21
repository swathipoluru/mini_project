package variables;

public class InstanceVariable {
	int i=124;
	short s=122;
	byte b=10;
	long l=3456;
	float f=10;   //float is store integer values also
	double d=0.09;
	char ch='s';
	boolean bool=true;
	public static void main(String[] args) {
		InstanceVariable obj1=new InstanceVariable();
		
		System.out.println(obj1.i);
		System.out.println(obj1.s);
		System.out.println(obj1.b);
	}
	
	

}
