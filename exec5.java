package day1;

public class exec5 {
	public static void main(String[]args) {
		int a=56;
		int b=34;
		System.out.println("Integer min_value:"+Math.min(a,b));
		System.out.println("Integer max_value:"+Math.max(a,b));
		byte c=1;
		byte d=2;
		System.out.println("Byte min_value:"+Math.min(c,d));
		System.out.println("Byte max_value:"+Math.max(c,d));
		short e=5;
		short f=7;
		System.out.println("Short min_value:"+Math.min(e,f));
		System.out.println("Short max_value:"+Math.max(e,f));
		long g=6;
		long h=8;
		System.out.println("Long min_value:"+Math.min(g,h));
		System.out.println("Long max_value:"+Math.max(g,h));
		float i=4.5f;
		float j=65.5f;
		System.out.println("float min_value:"+Math.min(i,j));
		System.out.println("float max_value:"+Math.max(i,j));
		double k=34;
		double l=67;
		System.out.println("double min_value:"+Math.min(k,l));
		System.out.println("double max_value:"+Math.max(k,l));
		double maximum=Math.max(a,Math.max(c,Math.max(e,Math.max(g,Math.max(i,k)))));
	    double minimum=Math.min(b,Math.min(d,Math.min(f,Math.min(h,Math.min(j,l)))));
	    System.out.println("overall minimum:"+minimum);
	    System.out.println("overall maximum:"+maximum);
		}

}
