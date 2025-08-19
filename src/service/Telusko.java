package service;

public class Telusko {

	private ICource cource;
	
	
	
	public Telusko(ICource cource) {
		this.cource = cource;
	}

	public void setCource(ICource cource) {  // ICource cource = new JavaCource();
		this.cource = cource;
	}

	public boolean buyTheCource(double amount) {
	
		return cource.buyTheCource(amount);
		
	}
}
