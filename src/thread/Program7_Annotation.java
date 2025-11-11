package thread;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.lang.reflect.Method;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.METHOD)

@interface Coforge
{
	String value() default "hello";
}
public class Program7_Annotation {
	@Coforge(value="this is value")
	public void show()
	{
		
	}
	public static void main(String[] args) throws NoSuchMethodException {
		Method method=Program7_Annotation.class.getMethod("show");
		Coforge ann=method.getAnnotation(Coforge.class);
		System.out.println(ann.value());
	}
}
