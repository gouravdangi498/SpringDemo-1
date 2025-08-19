package service;

public class SpringbootCource implements ICource {

	@Override
	public boolean buyTheCource(double amount) {
		System.out.println("Springboot cource is purchased and amount is "+amount);
		return true;
	}

}
