public class ShowCurrentTime {
	public static void main(String[] args) {
		// obtain total milliseconds since UNIX epoch
		long totalMilliseconds = System.currentTimeMillis();
		
		// obtain total seconds elapsed since UNIX epoch
		long totalSeconds = totalMilliseconds / 1000;
		// obtain current second
		long currentSecond = totalSeconds % 60;
		
		// obtain total minutes elapsed since UNIX epoch
		long totalMinutes = totalSeconds / 60;
		// obtain current minute
		long currentMinute = totalMinutes % 60;
		
		// obtain total hours elapsed
		long totalHours = totalMinutes / 60;
		// obtain current hour
		long currentHour = totalHours % 24;
		
		System.out.println("The current time (GMT) is:");
		System.out.print(currentHour + ":" + currentMinute + ":" +
		currentSecond);
		
	}

}
