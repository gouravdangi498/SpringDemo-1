package main;

import service.DevOps;
import service.JavaCource;
import service.SpringbootCource;
import service.Telusko;

public class Launch {

	public static void main(String[] args) {

//     Inversion of control-->in this Launch class work like IOC  -->That handle object creation.
		
		Telusko telusko=new Telusko(new SpringbootCource());//target object/class -->class in which some other class method used
		
//		JavaCource java=new JavaCource();
//		telusko.setCource(java);
//      new SpringbootCource --> dependent object --> whose method() is used by someone
		
//      injecting dependent objects into target class/object -->dependency injection(Design pattern)
		
//      setter injection
		telusko.setCource(new JavaCource());
		
		int age=16;
		age=18;
		System.out.println(age);
		
		//telusko.setCource(new SpringbootCource());
		
		//telusko.setCource(new DevOps());
		
		boolean ans=telusko.buyTheCource(4614.42);
		if(ans) {
			System.out.println("Enrolled for cource");
		}else {
			System.out.println("Failed for enroll.. ");
		}
	}

}
