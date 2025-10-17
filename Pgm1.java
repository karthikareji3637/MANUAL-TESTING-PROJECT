package JAVA_Homeworks;

public class Pgm1 {

	public static void main(String[] args) {
		int science_mark = 42;
		int math_mark = 40;
		int english_mark = 46;
		int total = science_mark + math_mark + english_mark;
		System.out.println("science mark is" +  science_mark);
		System.out.println("Maths mark is "+ math_mark);
		System.out.println("English mark is " + english_mark);
		System.out.println("total marks received is" +  total);
		int average_marks = total/3;
		System.out.println("average marks received is"  +  average_marks);
		
	}

}
