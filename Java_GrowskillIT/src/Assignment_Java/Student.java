package Assignment_Java;

class Student extends User implements ProgressTrackable{
	
	//String enrolledcourse2 = "Selenium";
	
	
Student(){
		
		//String enrolledcourse2 = "Selenium";
		
		//System.out.println("Enrolled course is : Selenium");
	}
 public void courseDisplay() {
	 
	 System.out.println("Enrolled course is : Automation Testing ");
 }

	public void enrollCourse() {
		
		
		System.out.println (" Enrolled course is :Java");	
	}
	
	//Student(String enrolledcourse2){
		
		//this.enrolledcourse2 =enrolledcourse2;
	//}/*
	
	
	Student(String name, String email, int userid){
		super(name,email,userid);
		//this.enrolledcourse2 =enrolledcourse2;
		
												}
	public void viewProfile() {
		
		//System.out.println("The first student details are :");
		System.out.println("Name: " + getName());
		System.out.println("Email id: " + getEmail());
		System.out.println("User id: "+ getUserid());
			
}
	
	
	public	void trackProgress() {
		System.out.println(" Students Progress can be used from TrackProgress Method");
	}
	
	
	
}
