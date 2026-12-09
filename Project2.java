package pack;
import java.io.FileNotFoundException;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Scanner;


/*
 * Program combines two csv files containing volume and speed
 * into one output file
 * @author Sean Wilford
 * @version 1.0
 * @since 10/31/2026
 */

public class Project2 {
	/*
	 * Main method
	 * @param none
	 */
	public static void main(String[] args) {
		ArrayList<RoadVolume> volList = null;
		ArrayList<RoadSpeed> speedList = null;
		Scanner console = new Scanner(System.in);
		FileHandler f = new FileHandler();
		Boolean worked = false;
		do {
			System.out.println("Enter Path and Name of Volume and Speed Data File");
			// first path will always be the path/filename of the volumeData
			// second path will always be the path/filename of the speedData
			String UI = console.nextLine(); // expecting the filepaths in one line
			String[] paths = UI.split(" "); // expecting them to be space delimited
			String volumePath = "";
			String speedPath = "";
			if (paths.length == 2) {
				volumePath = paths[0];
				speedPath = paths[1];
				// loops through this entire section until it successfully parses both input files
				try {
					System.out.println("Loading Volume Data");
					volList = f.loadVolumeData(volumePath);
					System.out.println("Volume Data Loaded");
					System.out.println("Loading Speed Data");
					speedList = f.loadSpeedData(speedPath);
					System.out.println("Speed Data Loaded");
					worked = true;
				} catch (FileNotFoundException | NumberFormatException | ParseException e) {
					System.out.printf("%s\n", e.getMessage());
					worked = false;
				} // end catch block
			} // end length check
			else { // this runs if the length isn't correct
				System.out.println("Incorrect Number of Values Entered");
				System.out.println("Please provide both files in a single line");
			}
		}while (worked == false);
		console.close();
		ArrayList<RoadSection> roadSections = new ArrayList<>();
		// populate the roadSections arrayList
		roadSections = createRoadSections(volList, speedList);
		// create the file
		f.writeRoadSectionData(roadSections);
		System.out.printf("File Successfully Created\n");
	}
	/*
	 * populates the array by matching the dates and times from each entry
	 * @param volumeList the list of volume data
	 * @param speedList the list of speed data
	 */
	public static ArrayList<RoadSection> createRoadSections(ArrayList<RoadVolume> volumeList, ArrayList<RoadSpeed> speedList) {
		ArrayList<RoadSection> RoadSections = new ArrayList<>();
		for (RoadVolume rv : volumeList) {
			// find the corresponding roadSpeed based on the date attribute of each
			for (RoadSpeed rs : speedList) {
				Boolean compareDate = rv.getDate().equals(rs.getDate());
				Boolean compareTime = rv.getTime().equals(rs.getTime());
				if (compareDate && compareTime) {
					RoadSections.add(new RoadSection(rv, rs));
				}
			} // end rs
		} // end rv
		return RoadSections;
	} // end createRoadSections
}
