import java.util.Scanner;
	public class Ejemploarre77{
	    public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);

		int boro[] = new int[6];
		
		System.out.println("Escriba el dato de sus dimensiones");
		boro[0]=sc.nextInt();
		boro[1]=sc.nextInt();
		boro[2]=sc.nextInt();
		boro[3]=sc.nextInt();
		boro[4]=sc.nextInt();
		boro[5]=sc.nextInt();
		
			for(int i=0; i<6; i++){
		System.out.println("Sus dimensiones contienen estos datos: "+boro[i]);
		}
	}
}


