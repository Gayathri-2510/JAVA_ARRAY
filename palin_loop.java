class palin_loop{
	public static void main(String args[]){
				for(int i=151;i<=156;i++){
		 int num = i;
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