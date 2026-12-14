package Builder;

public class Student {
	
	private int age;
	private int classNumber;
	private int subjectCount;
	private String name;
	private String studentId;
	private String aadharCard;
	private String teacherName;
	private String teacherId;
	
	private Student() {}
	
	public static StudentBuilder getBuilder() {
		return new StudentBuilder();
	}
	
	public static class StudentBuilder{		
		
		private int age;
		private int classNumber;
		private int subjectCount;
		private String name;
		private String studentId;
		private String aadharCard;
		private String teacherName;
		private String teacherId;
		

		public StudentBuilder setAge(int age) {
			this.age = age;
			return this;
		}

		public StudentBuilder setClassNumber(int classNumber) {
			this.classNumber = classNumber;
			return this;
		}

		public StudentBuilder setSubjectCount(int subjectCount) {
			this.subjectCount = subjectCount;
			return this;
		}

		public StudentBuilder setName(String name) {
			this.name = name;
			return this;
		}

		public StudentBuilder setStudentId(String studentId) {
			this.studentId = studentId;
			return this;
		}

		public StudentBuilder setAadharCard(String aadharCard) {
			this.aadharCard = aadharCard;
			return this;
		}

		public StudentBuilder setTeacherName(String teacherName) {
			this.teacherName = teacherName;
			return this;
		}

		public StudentBuilder setTeacherId(String teacherId) {
			this.teacherId = teacherId;
			return this;
		}
		
		public Student build() {
			Student obj = new Student();
			obj.age = this.age;
			obj.classNumber = this.classNumber;
			obj.subjectCount = this.subjectCount;
			obj.name = this.name;
			obj.studentId = this.studentId;
			obj.aadharCard = this.aadharCard;
			obj.teacherName = this.teacherName;
			obj.teacherId = this.teacherId;
			return obj;
		}
		
	}
}
