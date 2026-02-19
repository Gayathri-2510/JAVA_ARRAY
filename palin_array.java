import java.util.Scanner;
class palin_array{
	public static void main(String args[]){
		Scanner sc= new Scanner(System.in);
		int size=sc.nextInt();
		int a[]=new int[size];
		for(int i=0;i<size;i++){
			a[i]=sc.nextInt();}
		for(int i=0;i<size;i++){
		 int num = a[i];
    int n = num;
    int rev = 0;
    while (num > 0) {
        int digit = num % 10;
        rev = rev * 10 + digit;
        num = (int)num / 10;
    }
    if (n == rev) {
        System.out.println("Palindrome"+n);
    }
    else {
        System.out.println("Not Palindrome"+n);
    }
		}
		
		
}
}