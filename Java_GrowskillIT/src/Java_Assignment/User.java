package Java_Assignment;

public  abstract class User {

	protected String name;
	private String email;
	private int userid;
	//private String enrolledcourse2;
		
	/*public int getEnrolledcourse2() {
		return enrolledcourse2;
	}
	public void setEnrolledcourse2(int enrolledcourse2) {
		this.enrolledcourse2 = enrolledcourse2;
	*/
	abstract  public void viewProfile();
	//first student
		User(String name, String email,int userid){
			this.name=name;
			this.email=email;
			this.userid=userid;
			
													}
		User(String name){
			this.name =name;
			System.out.println("The first student details are :");
			System.out.println("Name: "+ name);
		}
		
		User(){
			
		}
public String getName() {
			return name;
						}

		public void setName(String name) {
			this.name = name;
											}

		public String getEmail() {
			return email;
									}

		public void setEmail(String email) {
			this.email = email;
											}

		public int getUserid() {
			return userid;
								}

		public void setUserid(int userid) {
			this.userid = userid;
											}
		/*public String getEnrolledcourse2() {
			return enrolledcourse2;
		}
		/*public void setEnrolledcourse2(String enrolledcourse2) {
			this.enrolledcourse2 = enrolledcourse2;
		}
		*/
		// second student
		
		void studentName() {
			System.out.println("The second student details are :  ");
			System.out.println(" Name : Anuja");
		}
		
		void studentEmail() {
			System.out.println(" Email id : anuja12@gmail.com");
		}
		void studentId() {
			System.out.println(" User id : 456");
		}
		
final void displayWelcome() {
			
			System.out.println("Welcome to EduSmart : A Mini Learning Management System");
			System.out.println("The user details are mentioned as :");
			System.out.println("The  first student details are: ");
								}
}





		

		
	
