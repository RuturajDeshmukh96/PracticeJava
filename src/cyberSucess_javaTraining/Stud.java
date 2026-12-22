package cyberSucess_javaTraining;

public class Stud {
	
	private String name ;
	private String emailid;
	private int marks;
	private int age ;
	private int ht ;
	private int phone ;
	public Stud(String name, String emailid, int marks, int age, int ht, int phone) {
		super();
		this.name = name;
		this.emailid = emailid;
		this.marks = marks;
		this.age = age;
		this.ht = ht;
		this.phone = phone;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getEmailid() {
		return emailid;
	}
	public void setEmailid(String emailid) {
		this.emailid = emailid;
	}
	public int getMarks() {
		return marks;
	}
	public void setMarks(int marks) {
		this.marks = marks;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public int getHt() {
		return ht;
	}
	public void setHt(int ht) {
		this.ht = ht;
	}
	public int getPhone() {
		return phone;
	}
	public void setPhone(int phone) {
		this.phone = phone;
	}
	@Override
	public String toString() {
		return "Stud [name=" + name + ", emailid=" + emailid + ", marks=" + marks + ", age=" + age + ", ht=" + ht
				+ ", phone=" + phone + "]";
	}
	
	

}
