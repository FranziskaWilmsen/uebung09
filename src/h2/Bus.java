package h2;

import java.util.ArrayList;

public class Bus {

	ArrayList <Passenger> passengers;
	
	public Bus() {
		this.passengers=new ArrayList<>();
	}
	
	public void enterBus(Passenger p) {
		passengers.add(p);
	}
	private void exitBus() {
		
		for (int i=passengers.size()-1; i>=0; i--) {
			
			Passenger verlaesstBus=passengers.get(i);
			
			if (verlaesstBus.planned==verlaesstBus.visited) {
				
				passengers.remove(i);
			}	
		}
	}
	
	public void nextStop(Passenger[] boarding) {
		
		for (int i=0;i< passengers.size(); i++) {
			
			Passenger naechsteStation=passengers.get(i);
			naechsteStation.visited+=1;
		}
		exitBus();
		
		for (int i = 0; i < boarding.length; i++) {
		    passengers.add(boarding[i]);
		}
	}
	public void nextStop() {
	    nextStop(new Passenger[0]);
	}
	
	public ArrayList<Passenger> findPassengersWithoutTickets() {
		
	    ArrayList<Passenger> schwarzfahrer = new ArrayList<>();
	    
	    int i = 0;
	    
	    while(i < passengers.size()) {
	        Passenger fahrschein = passengers.get(i);
	        
	        if (!fahrschein.ticket) {
	            schwarzfahrer.add(fahrschein);
	            passengers.remove(i); 
	        } 
	        else {
	            i++; 
	        }
	    }
	    return schwarzfahrer;
	}
		
	public void transferPassengers(Bus otherBus, String[] passengerNames) {
		    
		  ArrayList<Passenger> umsteigen = new ArrayList<>();

		  int j = 0;
		  while (j < passengers.size()) {
		        Passenger p = passengers.get(j);

		        
		        boolean match = false;
		        for (int h = 0; h < passengerNames.length; h++) {
		            String name = passengerNames[h];

		            if (p.name.equals(name)) {
		                match = true;
		                break;
		            }
		        }

		        if (match) {
		            
		            passengers.remove(j);
		            umsteigen.add(p);

		        } else {
		            j++; 
		        }
		    }

		  for (int k = 0; k < umsteigen.size(); k++) {
			    otherBus.passengers.add(umsteigen.get(k));
			}
		}
	}

