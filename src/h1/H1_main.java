package h1;

public class H1_main {

	public static void main (String[]args) {
		
		PrioListe notfaelle= new PrioListe();
		
		Patient A= new Patient ("A", 1);
		Patient B= new Patient ("B", 5);
		Patient C= new Patient ("C", 2);
		
		notfaelle.addPatient(A);
		notfaelle.addPatient(B);
		notfaelle.addPatient(C);
		
		Patient naechster=notfaelle.getNextPatient();
		
		System.out.println("Nächster Patient:"+naechster);
		
		System.out.println("Position von A: "+notfaelle.getPosition(A));
		System.out.println("Position von B: "+notfaelle.getPosition(B));
		System.out.println("Position von C: "+notfaelle.getPosition(C));
		
	}
	
	
	
}
