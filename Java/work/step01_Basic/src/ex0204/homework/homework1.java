package ex0204.homework;
import java.util.Scanner;
public class homework1 {


		
		
	private int score_get(int i, int j, int q) {
		int sum = i + j + q;
		return sum;
	}
	
	private double score_avr (int i, int j) {
		double avr = i / 3.0;
		return avr;
	}
	
	private String score_grade (double i) {
		if (i >= 90 || i == 100) {
			System.out.println("A");
		}else if (i >= 80) {
			System.out.println("B");
		}else if (i >= 70) {
			System.out.println("C");
		}else if (i >= 60) {
			System.out.println("D");
		}else if (i >= 50) {
			System.out.println("E");
		}else {
			System.out.println("F");
		}
		
	public void all (int i, double j, String k) {
		int score_get_result = this.score_get(90, 90, 90);
		System.out.println(score_get_result);
	}
		


	
	}
}
