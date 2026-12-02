package java8Features;

public class LambdaExpExample {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s = "This is example of Lambda expression";
		String str = "This is example of Anonymous Class in Java";
		lambdaExpPrint(s);
		anonymousClassPrint(str);
	}
	
	public static void lambdaExpPrint(String s) {
		RunnableEx re = () -> System.out.println("lambdaExpPrint: " + s);
		
		re.run();
		
	}

	public static void anonymousClassPrint(String s) {
		RunnableEx re = new RunnableEx() {
			
			@Override
			public void run() {
				System.out.println("anonymousClassPrint: "+ s);
			}
		};
		
		re.run();
	}
}

