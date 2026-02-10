package ex0205.arry;

class ArrayValue{
	//정수형 10개 저장하는 배열선언(선언과 동시에 임의값 지정)
	//int arry [] = new int [10];
	int arry [] = new int [] {1,2,3,4,5,6,7,8,9,10};

   /*printArrayvalue 메소드작성
       => 메소드 안에서 위에 선언된 배열방의 값을 출력한다.
   
	*/		
	public void printArrayvalue () {
		for (int i=0; i<arry.length; i++) {
			System.out.println(arry[i]);
		}
		arry[5] = 100;
		for (int i=0; i<arry.length; i++) {
			System.out.println(arry[i]);
		}
		
		System.out.println("---향상된 for문---");
		for (int q:arry) {
			System.out.println(q);
		}
		
		
	
	}
}

/////////////////////////////////////////////////
class ArrayValueExam{
	public static void main(String args []){
        // ArrayValue에 있는 printArrayvalue메소드 호출
		ArrayValue ar = new ArrayValue();
		 ar.printArrayvalue();

	}
}