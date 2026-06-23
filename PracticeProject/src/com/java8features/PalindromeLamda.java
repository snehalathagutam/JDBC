package com.java8features;

@FunctionalInterface
interface Palindrome {
	boolean palindrome(int a);
}

public class PalindromeLamda {

	public static void main(String[] args) {
		Palindrome p = (num) -> {
			int rev = 0, temp = 0, rem;
			temp = num;
			while (temp > 0) {
				rem = temp % 10;
				rev = 10 * rev + rem;
				temp = temp / 10;
			}
			if (num == rev)
				return true;
			return false;
		};
		System.out.println(p.palindrome(121));
	}

}
