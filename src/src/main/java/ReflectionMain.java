package src.main.java;

import java.lang.reflect.Field;

public class ReflectionMain {
public static void main(String[] args) throws ClassNotFoundException, NoSuchFieldException, SecurityException, InstantiationException, IllegalAccessException {
	Class cl=Class.forName("src.main.java.StudentData");
	Field fld=cl.getDeclaredField("age");
	fld.setAccessible(true);
	Object obj=cl.newInstance();
	fld.set(obj,36);
	StudentData stdt=(StudentData)obj;
	System.out.println(stdt.getAge()+ " Is the Value ");
}
}
