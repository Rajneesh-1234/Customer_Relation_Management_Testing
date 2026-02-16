package base;

public class MyThread {
	public static void sleepTime(Long time) {
		try {
			Thread.sleep(time);
		} catch (InterruptedException e) {
			System.out.println("Timing Exception: " + e.getMessage());
			e.printStackTrace();
		}
	}
}
