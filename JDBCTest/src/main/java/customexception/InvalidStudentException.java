package customexception;

import java.util.HashSet;
import java.util.Set;

public class InvalidStudentException extends Exception {
	public InvalidStudentException(){
		
	}
	public InvalidStudentException(String msg) {
		super(msg);
	}
	
	public void isValidName(String s) throws InvalidStudentException {
		if(s==null)
			throw new InvalidStudentException("Name is null !!");
		if(s.length()==0)
			throw new InvalidStudentException("Name has 0 length !!");
		for(char c:s.toCharArray())
			if(Character.isDigit(c))
				throw new InvalidStudentException("Name contains numeric digit !!");
	}
	
	public void isValidEmail(String s) throws InvalidStudentException {
		if(s==null)
			throw new InvalidStudentException("Email is null !!");
		if(s.length()==0)
			throw new InvalidStudentException("Email has 0 length !!");
		Set<Character> set=new HashSet<Character>();
		for(char c:s.toCharArray())
			set.add(c);
		if(!set.contains('@'))
				throw new InvalidStudentException("Email doesn't contain '@' !!");
	}
	public void isValidAge(int a) throws InvalidStudentException {
		if(a<0)
			throw new InvalidStudentException("Age cannot be Negative !!");
	}
	public void isValidMob(long mb) throws InvalidStudentException {
		String ms=String.valueOf(mb);
		if(ms.length()!=10)
			throw new InvalidStudentException("Mobile number must have 10 digits exactly !!");
	}
}
