package dic_01;

public class ClockTest {

	public static void main(String[] args) {
		
		Clock myClock = new Clock();
			
		myClock.currentTime = 9; //mattina
		myClock.displayPartOfTheDay();
		myClock.currentTime = 15; //pomeriggio
		myClock.displayPartOfTheDay();
		myClock.currentTime = 20; //sera
		myClock.displayPartOfTheDay();
		myClock.currentTime = 23; //notte
		myClock.displayPartOfTheDay();
		myClock.currentTime = 25; //orario inesistente
		myClock.displayPartOfTheDay();
	}

}
