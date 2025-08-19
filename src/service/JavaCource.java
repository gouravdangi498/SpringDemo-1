package service;

public class JavaCource implements ICource {

	@Override
	public boolean buyTheCource(double amount) {
		System.out.println("Java cource is purchased and amount is "+amount);
		return true;
	}

}
