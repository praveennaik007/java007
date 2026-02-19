package encapsulation;

public class Student_Login {
	private String un;
	private String pwd;

	public Student_Login(String un, String pwd) {
		super();
		this.un = un;
		this.pwd = pwd;
	}

	public String getUn() {
		return un;
	}

	public void setUn(String un) {
		this.un = un;
	}

	public String getPwd() {
		return pwd;
	}

	public void setPwd(String pwd) {
		this.pwd = pwd;
	}

	public boolean login(String u, String p) {
		return un.equals(u) && pwd.equals(p);
	}

}
