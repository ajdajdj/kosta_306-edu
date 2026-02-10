package ex0205.homework;
import java.util.Scanner;
public class homework2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		boolean run = true;
		int studentNum = 0;
		int [] scores = null;
		Scanner scanner = new Scanner(System.in);
		
		while(run) {
			System.out.println("------------");
			System.out.println("1. 학생수 : 2. 점수입력 : 3. 점수리스트 : 4. 분석 : 5. 종료");
			System.out.println("------------");
			System.out.println("선택> ");
			
			int selectNo = scanner.nextInt();
			int peoplenum = scanner.nextInt();
			int n = scanner.nextInt();
			int [] arr = new int[n];
			
			
			if (selectNo == 1) {
				System.out.println("학생수를 입력 : ");
				studentNum += peoplenum;
			}else if (selectNo == 2) {
				System.out.println("점수를 입력");
				int [] scores +=  int []a rr;
				
			}
			
			
			
			
		}
	}

}
