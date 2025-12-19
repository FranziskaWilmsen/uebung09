package h2;

public class H2_main {

	    public static void main(String[] args) {
	        

	        Bus busA = new Bus();
	        Bus busB = new Bus();

	        Passenger a = new Passenger("a", 2, true);
	        Passenger b = new Passenger("b", 1, false);
	        Passenger c = new Passenger("c", 3, true);

	        busA.enterBus(a);
	        busA.enterBus(b);
	        busA.enterBus(c);

	        
	        busA.nextStop();

	        System.out.println("Schwarzfahrer: " + busA.findPassengersWithoutTickets().size());

	        
	        busA.transferPassengers(busB, new String[]{"a", "c"});

	        System.out.println("Bus A Passagiere: " + busA.passengers.size()); 
	        System.out.println("Bus B Passagiere: " + busB.passengers.size()); 
	    }
	}


