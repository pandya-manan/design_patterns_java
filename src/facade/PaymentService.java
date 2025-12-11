package facade;

import java.util.UUID;

/*
 * To help with the payments 
 */
public class PaymentService {
	
	public String charge(TripRequest tripRequest)
	{
		//Extract the necessary information from trip request related to do the payment
		String last4=tripRequest.cardLast4();
		String origin=tripRequest.origin();
		String destination=tripRequest.destination();
		
		//Simulate the process of payment
		System.out.println("----[Payment] Charging Card------"+last4);
		System.out.println("Origin: "+origin);
		System.out.println("Destination: "+destination);
		return "PM-"+UUID.randomUUID();
		
	}

}
