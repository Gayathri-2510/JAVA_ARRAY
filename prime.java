import java.util.Scanner;
class prime{
	public static void main(String args[]){
		Scanner sc= new Scanner(System.in);
		int n=sc.nextInt();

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