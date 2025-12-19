package h1;

import java.util.ArrayList;

public class PrioListe {

	
	ArrayList <Patient> myList = new ArrayList <>();
	
	public void addPatient(Patient p) {
		
		int i=0;
		while (i<myList.size() && myList.get(i).prio<p.prio) {
			i++;
			
		}
		myList.add(i,p);
	}
	
	public Patient getNextPatient() {
		
		return myList.remove(0);

	}
	
	public int getPosition (Patient p) {
		
		return myList.indexOf(p);
	} 
}
