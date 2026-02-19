import java.util.Scanner;
class prime_array{
	public static void main(String args[]){
		Scanner sc= new Scanner(System.in);
		int size=sc.nextInt();
		int a[]=new int[size];
		for(int i=0;i<size;i++){
			a[i]=sc.nextInt();}
		for(int i=0;i<size;i++){
		int n = a[i];
    int c = 1;
    for (int j = 2; j < n; j++) {
        if (n % j == 0) {
            c++;
            break;
        }
    }
    if (c == 1) {
        System.out.println("Prime"+n);
    }
    else {
        System.out.println("Not Prime"+n);
    }
		}
		
		
}
}