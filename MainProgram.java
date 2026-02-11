package javaapp1102026;

public class MainProgram {

	public static void main(String[] args) {
		Employee employee = new Employee();
		employee.setEmployeeId(101);
		employee.setFirstName("Shaik");
		employee.setLastName("Mujaheed Ahmed");
		employee.setDateOfJoining("11/02/2026");
		employee.setEmailId("mujueheed766@gmail.com");
		employee.setMobileNumber("9573632158");
		
		
		int empId = employee.getEmployeeId();
		System.out.println("the employee id : "+empId);
		
		String fName = employee.getFirstName();
		System.out.println("the employee first Name : "+fName);
		
		String lName = employee.getLastName();
		System.out.println("the employee Last Name : "+lName);
		
		String dJoining = employee.getDateOfJoining();
		System.out.println("the employee Joining Date : "+dJoining);
		
		String eId = employee.getEmailId();
		System.out.println("the employee Email id : "+eId);
		
		String eMobileNo = employee.getMobileNumber();
		System.out.println("the employee Mobile No : "+eMobileNo);
	}

}
