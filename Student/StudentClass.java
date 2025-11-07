package Student;

public class StudentClass {
	String name;
	String surname;
	String id;
	int age;
	public StudentClass(String name, String surname, int age, String id) {
		this.name=name;
		this.surname=surname;
		this.age=age;
		this.id=id;
	}
	public String getName() {
		return name;
	}
	public String getSurname() {
		return surname;
		
	}
	public String getID() {
		return id;
		
	}
	public int getAge() {
		return age;
	}

}
