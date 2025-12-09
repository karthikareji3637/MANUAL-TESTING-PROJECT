package Assignment_Java;

public class Main {

	public static void main(String[] args) {
		
		
		
		Student st = new Student("Karthika","karthika@gmail.com", 123);
		//Student st1= new Student("automation");
		
		st.displayWelcome();
		st.viewProfile();
		st.enrollCourse();
		st.studentName();
		st.studentEmail();
		st.studentId();
		st.courseDisplay();
		st.trackProgress();
		
		Instructor obj =new Instructor();
		
		obj.createCourse("Java", "Automation testing");
		obj.viewProfile();
		
		Course co = new Course(" Java and Automation testing",125);
		co.showCourseDetails();
		
		Admin ad= new Admin("Karthika");
		ad.viewProfile();
		ad.removeUser();
		
		
		//obj.createdCourse1 ="Java";
		//obj.createdCourse2 ="Automation testing";
		
		//obj.getCreatedCourse1();
		//obj.getCreatedCourse2();
		
		
		//st.trackProgress();

		

	}

}
