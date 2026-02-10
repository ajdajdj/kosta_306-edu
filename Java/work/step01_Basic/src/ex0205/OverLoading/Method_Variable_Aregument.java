package ex0205.OverLoading;

class Test {
	public void aa(int ... i) { // 매개값을 0개 이상 허용한다/배열처럼 사용
		System.out.println("aa call...");
		System.out.println("i = " + i);
		
		for(int a:i) {
			System.out.println(a + " ");
		}
		
		System.out.println("\n-------------------");
		
		System.out.println("------------------");
	}
	
	public void bb(int i , String ...s) {
		
	}
}


public class Method_Variable_Aregument {
	public static void main(String[] args) {
		Test t = new Test();
		t.aa(3);
		t.aa(3,4,6);
		
		t.bb(4,  "aaa", "b", "c");
	}
}
