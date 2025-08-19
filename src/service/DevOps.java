package service;

public class DevOps implements ICource {

	@Override
	public boolean buyTheCource(double amount) {
		System.out.println("DepOps cource is purchased and amount is "+amount);
		return true;
	}

}
