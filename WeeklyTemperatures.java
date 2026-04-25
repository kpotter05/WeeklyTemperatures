import java.util.ArrayList;
import java.util.Scanner;

public class WeeklyTemperatures {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		
		ArrayList<String> days = new ArrayList<>();
		ArrayList<Double> temps = new ArrayList<>();
		
		days.add("Monday");
		days.add("Tuesday");
		days.add("Wednesday");
		days.add("Thursday");
		days.add("Friday");
		days.add("Saturday");
		days.add("Sunday");
		
		System.out.println("Enter the average temperature for each day of the week.");
		
		for (int i = 0; i < days.size(); i++) {
			String dayName = days.get(i);
			System.out.print("Enter the average temperature for " + dayName + ": ");
			double temp = scanner.nextDouble();
			temps.add(temp);
		}
		
		scanner.nextLine();
		
		String choice = "";
		
		while(true) {
			System.out.println();
			System.out.println("Type a day of the week (Monday-Sunday), 'week' for full report, or 'exit' to quit:");
			choice = scanner.nextLine().trim();
			String lowerChoice = choice.toLowerCase();
			
			if (lowerChoice.equals("exit")) {
				System.out.println("Goodbye.");
				break;
			}
			else if (lowerChoice.equals("week")) {
				double sum = 0.0;
				
				System.out.println("Weekly temperatures:");
				for (int i = 0; i < days.size(); i++) {
					System.out.println(days.get(i) + ": " + temps.get(i));
					sum += temps.get(i);
				}
				
				double average = sum / days.size();
				System.out.println("Weekly average temperature: " + average);
			}
			else {
				int foundIndex = -1;
				
				for (int i = 0; i < days.size(); i++) {
					if (days.get(i).equalsIgnoreCase(choice)) {
						foundIndex = i;
						break;
					}
				}
				
				if (foundIndex != -1) {
					System.out.println("Temperature for " + days.get(foundIndex) + ": " + temps.get(foundIndex));
				} else {
					System.out.println("Invalid input. Please enter a valid day, 'week' or 'exit'.");
				}
			}
		}
		
		scanner.close();
	}
}
