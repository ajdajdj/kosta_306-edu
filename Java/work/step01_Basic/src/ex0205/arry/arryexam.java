package ex0205.arry;

public class arryexam {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(args);
		System.out.println(args.length);
		
		/*for (int i=0; i<args.length ; i++) {
			System.out.println(args[i]);
		}	
		*/
		//만약 두개의 숫자값이 전달되었다고 가정하고 합을 출력해라
		System.out.println(args[0] + args[1]);
		int no = Integer.parseInt(args[0]);
		int no1 = Integer.parseInt(args[1]);
		
		System.out.println(no + no1);
	}

}
