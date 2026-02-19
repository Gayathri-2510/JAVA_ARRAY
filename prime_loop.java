class prime_loop{
	public static void main(String args[]){
		
		for(int i=1;i<=100;i++){
		int n = i;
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