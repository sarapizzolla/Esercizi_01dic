package dic_01;

public class Clock {
	public int currentTime;
	
	public void displayPartOfTheDay() {
		if ((currentTime >=6) && (currentTime <=11)) { //dalle 06:00 alle 11:59
			System.out.println("Mattina");
		} else if ((currentTime >=12) && (currentTime <=17)) { //dalle 12:00 alle 17:59
			System.out.println("Pomeriggio");
		} else if ((currentTime >=18) && (currentTime <=22)) { //dalle 18:00 alle 22:59
			System.out.println("Sera");
		} else if (((currentTime == 23) || (currentTime >=00) && (currentTime <=5))) { //dalle 23:00 alle 05:59
			System.out.println("Notte");
		} else {
			System.out.println("Orario inesistente!");
		}
	}
	
		
}


