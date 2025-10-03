
public class MaxMin {

	public static void main(String[] args) {
	
		
		int x,y,z;
		int max,min;
		
		x=1001;
		y=2005;
		z=300;
		
		
		if(x>y) {
			max=x;
			min=y;
		}
		else {
			max=y;
			min=x;
		}
		if(z > max) max=z;
		if(z<min) min=z;
		
		System.out.println("max------>"+max);
		
		System.out.println("min------>"+min);
		
	}

}
