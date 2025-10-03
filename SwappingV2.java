
public class SwappingV2 {

	public static void main(String[] args) {
	
		int x=100,y=200;
		
		
		System.out.println("before swapping ");
		System.out.println("x---->"+x);
		System.out.println("y---->"+y);
		
		
		x = x-y;
		y = x+y;// x-y +y
		x = -x+y;// -(x-y) +x
		
		
		
		System.out.println("after swapping ");
		System.out.println("x---->"+x);
		System.out.println("y---->"+y);
		
	}

}
