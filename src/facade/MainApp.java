package facade;

import java.time.LocalDate;

public class MainApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		TripPlannerFacade tripPlannerFacade=new TripPlannerFacade();
		LocalDate departDate=LocalDate.now().plusMonths(2);
		LocalDate returnDate=departDate.plusDays(5);
		TripRequest tripRequest=new TripRequest("BDQ","BLR",departDate,returnDate,3,"9009");
		TripConfirmation tripConfirmation=tripPlannerFacade.bookCompleteTrip(tripRequest);
		System.out.println();
		
		System.out.println("--------TRIP DETAILS----------");
		System.out.println("Trip ID: "+tripConfirmation.tripId());
		System.out.println("Flight Booking ID: "+tripConfirmation.flightRef());
		System.out.println("Hotel Booking ID: "+tripConfirmation.hotelRef());
		System.out.println("Payment Success ID: "+tripConfirmation.paymentRef());
		System.out.println("----------------------------------");
	}

}
