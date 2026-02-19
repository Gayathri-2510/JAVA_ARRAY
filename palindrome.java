class palindrome{
	public static void main(String args[]){
		 int num = 151;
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