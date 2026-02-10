package ex0203.Switch;

public class Switch_exam01 {
	// 1 ~ 12사이의 난수를 발생한다.
	public static void main(String[] args) {
		double nansu = Math.random()*12 + 1;
		System.out.println("난수 =" + nansu);
		int month = (int)nansu;
		System.out.println("변환 =" + month);
		
		// if 문
		int endDay = 31;
		
		if(month == 2) endDay=28;
		else if(month==4 || month==6 || month==9 || month==10)endDay=30;
		System.out.println(month+"월은 " + endDay + "일까지 있습니다.");
		
		
		//switch
		switch(month) {
		case 2 :
			endDay=28;
			break;
		case 4,6,9,11: endDay=30; break; 
		default : endDay=31;
		}
		
		
		
		
		
		
		System.out.println(month+"월은 " + endDay + "일까지 있습니다.");
		
		}
	}
	
