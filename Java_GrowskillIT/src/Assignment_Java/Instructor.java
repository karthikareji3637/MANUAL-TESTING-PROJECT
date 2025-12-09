package Assignment_Java;

public class Instructor extends User
{

	public String createdCourse1;
	public String createdCourse2;
	
	void createCourse(String courseName, String courseName1) {
		
		this.createdCourse1 = courseName;
		this.createdCourse2 = courseName1;
		
	}
	
	
	public void viewProfile() {
		
		System.out.println("The instructor is teaching two courses as follows :");
		
		System.out.println("The first course is :"+createdCourse1);
		System.out.println("The second course is :"+createdCourse2);
		
		
		
	}

	
	

}
