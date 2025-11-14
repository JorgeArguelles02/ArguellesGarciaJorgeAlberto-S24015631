import java.util.Scanner;
	public class Array{
	    public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);

		int dias[] = new int[12];
				
			for(int i=0; i<12; i++){
				dias[i]=sc.nextInt();
			}
				System.out.println("Marzo tiene " +dias[2]+ " días" );
	}
}
