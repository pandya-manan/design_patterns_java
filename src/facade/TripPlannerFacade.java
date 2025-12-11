package facade;

import java.util.UUID;

/*
 * Role facade dashboard
 */
public class TripPlannerFacade {

	private FlightBookingService flightBookingService;
	private HotelBookingService hotelBookingService;
	private PaymentService paymentService;
	
	public TripPlannerFacade()
	{
		flightBookingService=new FlightBookingService();
		hotelBookingService=new HotelBookingService();
		paymentService=new PaymentService();
	}
	
	public TripConfirmation bookCompleteTrip(TripRequest tripRequest)
	{
		System.out.println("[Facade] Starting to book trip........");
		String flightConf=flightBookingService.bookFlight(tripRequest);
		String hotelConf=hotelBookingService.bookHotel(tripRequest);
		String paymentConf=paymentService.charge(tripRequest);
		String tripId="TRIP-"+UUID.randomUUID();
		System.out.println("[Facade] Trip booking completed........"+tripId);
		return new TripConfirmation(tripId,flightConf,hotelConf,paymentConf);
		
	}
}
