package poo.app;
import poo.razionali.Razionale;

public class TestRazionali{
	public static void main( String[] args ){
		System.out.println("Calcolo di -5/4+12/8*36/10+8/6:34/12");
		Razionale r1=new Razionale(-5,4);
		Razionale r2=new Razionale(12,8);
		Razionale r3=new Razionale(36,10);
		Razionale r4=new Razionale(8,6);
		Razionale r5=new Razionale(34,12);

		Razionale r=r1.add( r2.mul(r3) ).add(r4.div(r5));
		System.out.println("-5/4+12/8*36/10+8/6:34/12="+r);

		double stat=Razionale.statisticaAdd();
		System.out.println("stat add="+stat);
    }//main
}//TestRazionali