import org.springframework.context.annotation.AnnotationConfigApplicationContext;
//import org.studyeasy.car.Corolla;
//import org.studyeasy.car.Swift;
import org.studyeasy.interfaces.Car;

public class App {

	public static void main(String[] args) {
				
		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
		
		String param = "swift";
		//String param = "corolla";
		
		Car myCar = context.getBean(param, Car.class);
		
		myCar.specs();
		
		context.close();
		

	}

}