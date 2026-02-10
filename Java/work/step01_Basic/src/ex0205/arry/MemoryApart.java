package ex0205.arry;

class MultiArray{
//정수형 2차원 배열 8*9
	//int arry1 [][] = new int [8][9];
	int [][] arr = new int [8][9];
	//int [][] arr = new int [][] {
		//{1, 3, 4},
		//{2,4,6,8,}
	//};
//메소드이름 :array99
	//for loop 를 사용하여 
	//배열에 곱한 (구구단)결과저장
	//배열에 결과를 꺼내출력
	public void array99() {
		//arr[0] = new int[3];
		
		System.out.println(arr); // 주소
		System.out.println(arr[0]); // 주소
		
		for (int row = 0; row < arr.length ; row++) {
			for(int col=0; col<arr[row].length;col++) {
				arr[row][col] = (row+2) * (col+1);
				System.out.print(arr[row][col]+ " ");
			}
			System.out.println();
		}
		
		System.out.println("---개선 for---");
		for(int [] row:arr) {
			for(int v :row) {
				System.out.println(v+" ");;
				
			}
		}
	}
		
	
		
		
}
public class MemoryApart{
//main메소드에서 
//MultiArray객체의 array99메소드호출
	
}

