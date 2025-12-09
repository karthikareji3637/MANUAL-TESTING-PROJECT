package Assignment_Java;

public class Course {

	String title;
	int durationInHours;
	final int maxStudents = 2;
	
	Course(String title,int durationInHours){
		
		this.title=title;
		this.durationInHours =durationInHours;
		//System.out.println("The course title is "+title);
		//System.out.println("The duration of the course is" +durationInHours);
		
	}
	Course(String title){
		this.title =title;
		
	}
	
	void showCourseDetails() {
		
		System.out.println("The course title is "+ title);
		System.out.println("The duration of the course is "+ durationInHours + " hrs");
		System.out.println("These are only " +  maxStudents + " students currently available  for this course");
	}
	
}
