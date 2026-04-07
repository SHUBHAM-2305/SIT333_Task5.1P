package sit707_week5;

import org.junit.AfterClass;
import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.Test;

public class WeatherControllerTest {

	private static WeatherController wController;
	private static double[] hourlyTemperatures;
	private static double expectedMin;
	private static double expectedMax;
	private static double expectedAverage;

	@BeforeClass
	public static void setUp() {
		System.out.println("=== Setup started ===");

		// Arrange
		wController = WeatherController.getInstance();
		int nHours = wController.getTotalHours();
		hourlyTemperatures = new double[nHours];

		double sum = 0;
		expectedMin = 1000;
		expectedMax = -1;

		for (int i = 0; i < nHours; i++) {
			hourlyTemperatures[i] = wController.getTemperatureForHour(i + 1);

			if (hourlyTemperatures[i] < expectedMin) {
				expectedMin = hourlyTemperatures[i];
			}

			if (hourlyTemperatures[i] > expectedMax) {
				expectedMax = hourlyTemperatures[i];
			}

			sum += hourlyTemperatures[i];
		}

		expectedAverage = sum / nHours;

		System.out.println("=== Setup finished ===");
	}

	@AfterClass
	public static void tearDown() {
		System.out.println("=== Cleanup started ===");
		if (wController != null) {
			wController.close();
		}
		System.out.println("=== Cleanup finished ===");
	}

	@Test
	public void testStudentIdentity() {
		String studentId = "225142554";
		Assert.assertNotNull("Student ID is null", studentId);
	}

	@Test
	public void testStudentName() {
		String studentName = "Shubham Rana";
		Assert.assertNotNull("Student name is null", studentName);
	}

	@Test
	public void testTemperatureMin() {
		System.out.println("+++ testTemperatureMin +++");

		// Act
		double actualMin = wController.getTemperatureMinFromCache();

		// Assert
		Assert.assertEquals(expectedMin, actualMin, 0.001);
	}

	@Test
	public void testTemperatureMax() {
		System.out.println("+++ testTemperatureMax +++");

		// Act
		double actualMax = wController.getTemperatureMaxFromCache();

		// Assert
		Assert.assertEquals(expectedMax, actualMax, 0.001);
	}

	@Test
	public void testTemperatureAverage() {
		System.out.println("+++ testTemperatureAverage +++");

		// Act
		double actualAverage = wController.getTemperatureAverageFromCache();

		// Assert
		Assert.assertEquals(expectedAverage, actualAverage, 0.001);
	}
	
	@Test
	public void testTemperaturePersist() {
		/*
		 * Remove below comments ONLY for 5.3C task.
		 */
//		System.out.println("+++ testTemperaturePersist +++");
//		
//		// Initialise controller
//		WeatherController wController = WeatherController.getInstance();
//		
//		String persistTime = wController.persistTemperature(10, 19.5);
//		String now = new SimpleDateFormat("H:m:s").format(new Date());
//		System.out.println("Persist time: " + persistTime + ", now: " + now);
//		
//		Assert.assertTrue(persistTime.equals(now));
//		
//		wController.close();
	}
}