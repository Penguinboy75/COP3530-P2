package pack;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Scanner;

/*
 * FileHandler class
 * handles the files
 */
public class FileHandler {
	/*
	 * Method to populate the roadVolume lists
	 * @param filename the filepath given by the user
	 */
	public ArrayList<RoadVolume> loadVolumeData(String filename) throws FileNotFoundException, ParseException, NumberFormatException{
		File volumeData = new File(filename);
		Scanner volScan = new Scanner(volumeData);
		String line = volScan.nextLine(); // skip headers
		ArrayList<RoadVolume> list = new ArrayList<>();
		while (volScan.hasNextLine()) {
			line = volScan.nextLine();
			String[] data = line.split(",");
			// begin parsing
			// data[0] holds the date in the format
			// 02/07/15
			SimpleDateFormat parser = new SimpleDateFormat("MM/dd/yy");
			SimpleDateFormat formatter = new SimpleDateFormat("MM/dd/yyyy");
			Date date = new Date();
			date = parser.parse(data[0]);
			// currently: MM/dd/yy
			// needs to be: MM/dd/yyyy
			String sDate = formatter.format(date);
			date = formatter.parse(sDate);
			String time = data[1];
			int sensor1 = Integer.parseInt(data[2]);
			int sensor2 = Integer.parseInt(data[3]);
			int sensor3 = Integer.parseInt(data[4]);
			int sensor4 = Integer.parseInt(data[5]);
			list.add(new RoadVolume(date, time, sensor1, sensor2, sensor3, sensor4));
			
		}
		
		return list;
	}
	/*
	 * Method to populate the roadSpeed list
	 * @param filename the filepath given by the user
	 */
	public ArrayList<RoadSpeed> loadSpeedData(String filename) throws FileNotFoundException, ParseException, NumberFormatException{
		File speedData = new File(filename);
		Scanner speedScan = new Scanner(speedData);
		String line = speedScan.nextLine(); // skip headers
		ArrayList<RoadSpeed> list = new ArrayList<>();
		while (speedScan.hasNextLine()) {
			line = speedScan.nextLine();
			String[] data = line.split(",");
			// begin parsing
			// data[0] holds the date in the format
			// 2015-02-05
			SimpleDateFormat parser = new SimpleDateFormat("yyyy-MM-dd");
			SimpleDateFormat formatter = new SimpleDateFormat("MM/dd/yyyy");
			Date date = new Date();
			date = parser.parse(data[0]);
			// currently: yyyy-mm-dd
			// needs to be: MM/dd/yyyy
			String sDate = formatter.format(date);
			date = formatter.parse(sDate);
			String time = data[1];
			double sensor1 = Double.parseDouble(data[2]);
			double sensor2 = Double.parseDouble(data[3]);
			list.add(new RoadSpeed(date, time, sensor1, sensor2));
		}
		speedScan.close();
		return list;
	}
	public void writeRoadSectionData(ArrayList<RoadSection> RoadSections) {
		/*
		 * Create a new csv file called “Road_Section_Data.csv”
		 * @param RoadSections the list of RoadSections to generate the csv file from
		 */
		File out = new File("Road_Section_Data.csv");
		try {
			out.createNewFile();

		} catch (IOException e) {
			System.out.printf("%s", e);

		} // creates the file
		PrintWriter p = null;
		try {
			p = new PrintWriter(out);
		} catch (FileNotFoundException e) {
			System.out.printf("%s", e);

			e.printStackTrace();
		} // opens the file
		
		// now we have to load the headers
		p.printf("Date,Time,"
				+ "Volume_Sensor_2003,Volume_Sensor_2004,Volume_Sensor_2005,Volume_Sensor_2006,"
				+ "Speed_Sensor_2282,Speed_Sensor_2293,"
				+ "Volume_Total,Volume_Avg,Speed_Avg\n");
		
		for (RoadSection r : RoadSections) {
			p.println(r.getFileData());
		}
		p.close();
		
	}
}
