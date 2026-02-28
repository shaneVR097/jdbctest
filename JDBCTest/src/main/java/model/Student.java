package model;

public class Student {
//	private int id;
	private String nm;
	private String eml;
	private int age;
	private long mb;
	public Student() {
		
	}
	public Student(/*int id,*/ String nm, String eml,int age, long mb) {
//		setId(id);
		setNm(nm);
		setEml(eml);
		setAge(age);
		setMb(mb);
	}

//	public int getId() {
//		return id;
//	}
//	public void setId(int id) {
//		this.id = id;
//	}
	public String getNm() {
		return nm;
	}
	public void setNm(String nm) {
		this.nm = nm;
	}
	public String getEml() {
		return eml;
	}
	public void setEml(String eml) {
		this.eml = eml;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public long getMb() {
		return mb;
	}
	public void setMb(long mb) {
		this.mb = mb;
	} 
}
