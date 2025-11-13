import java.util.Scanner;
	public class Ejemploarre3{
	    public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);

		int boro[] = new int[6];
				
			for(int i=0; i<6; i++){
				boro[i]=sc.nextInt();
				System.out.println(boro[i]);
				System.out.println("Sus dimensión contienen este dato: "+boro[i]);
		}
	}
}

