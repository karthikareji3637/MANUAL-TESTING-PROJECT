package JAVA_Homeworks;

public class Pgm2 {

	public static void main(String[] args) {
	
		System.out.println("Marks of the student as follows");
		int science_mark = 70;
		int math_mark = 55;
		int english_mark = 95;
		int total = science_mark + math_mark + english_mark;
		System.out.println("science mark is " +  science_mark);
		System.out.println("Maths mark is "+ math_mark);
		System.out.println("English mark is " + english_mark);
		System.out.println("total marks received is " +  total);
		float average_marks = total/3;
		System.out.println("average marks received is "  +  average_marks);
		
		if(average_marks>=90 && average_marks<100)
		{
			System.out.println("Excellent Performance and the grade is A+ ");
		}
		else if (average_marks>=75 && average_marks<=89) 
		{
			System.out.println("Excellent Performance and the grade is A ");
		}
		else if (average_marks>=60 && average_marks<=74)
		{
			System.out.println("Keep Improving and the grade is B ");	
		}
		else if (average_marks>=40 && average_marks<=59)
		{
			System.out.println("Keep Improving and the grade is C ");	
		}
		else 
		{
			if(average_marks<=40) {
				System.out.println("You are failed, please work harder next time ");
			}
			
		}
		
		
	}

}
