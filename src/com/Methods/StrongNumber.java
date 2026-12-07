package com.Methods;
import java.util.*;
public class StrongNumber {

	
 void main() {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number:");
		int n=sc.nextInt();
		 boolean result=isStrong(n);
			if(result) {
				System.out.println("Strong Number");
			}
			else {
				System.out.println("Not a Strong Number");
			}
		
 }
	 boolean isStrong(int n) {
 int original=n;
	int sum=0;
while(original>0) {
		int fact=1;
		int digit=original%10;
		for(int i=1;i<=digit;i++) {
			fact=fact*i;
		}

		sum=sum+fact;
		original=original/10;
		
}	
return sum==n;
		}
}
 


