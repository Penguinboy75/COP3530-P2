package pack;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

public class RoadSection {
	private RoadVolume roadVolume;
	private RoadSpeed roadSpeed;
	private int volumeTotal;
	private double volumeAvg;
	private double speedAvg;
	// end variable declaration
	
	RoadSection(RoadVolume roadVolume, RoadSpeed roadSpeed){
		this.roadVolume		= roadVolume;
		this.roadSpeed		= roadSpeed;
		this.volumeTotal 	= this.calcVolumeTotal();
		this.volumeAvg 		= this.calcVolumeAvg();
		this.speedAvg 		= this.calcSpeedAvg();
	} // end RoadSection constructor
	
	/* fileData
	 * Builds a return string from the different data
	 */
	public String getFileData() {
		/*
		 * The output of the Date string must match the format MM/dd/yyyy
		 */
		String ret = "";
		// begin generating the return string
		// let's go ahead and reformat that date string right there mhm yes okay thank you very much
		Date date = this.roadVolume.getDate();
		SimpleDateFormat newForm = new SimpleDateFormat("MM/dd/yyyy");
		String strDate = newForm.format(date);
		// mkay now that you've got the date strin formatted mkay lets go ahead and just scooch
		// that bad boy in here with a good ol ret += command right here
		// to append that bad boy, mkay?
		ret += strDate;
		// should be formatted MM/DD/YYYY
		ret += ",";
		ret += this.roadVolume.getTime();
		ret += ",";
		ret += this.roadVolume.getFileData();
		ret += ",";
		ret += this.roadSpeed.getFileData();
		ret += ",";
		ret += this.calcVolumeTotal();
		ret += ",";
		ret += this.calcVolumeAvg();
		ret += ",";
		double sAvg = this.calcSpeedAvg();
		sAvg = sAvg * 100;
		sAvg = Math.round(sAvg);
		sAvg = sAvg / 100;
		ret += sAvg;
		return ret;
	}
	
	
	// roadVolume
	public RoadVolume getRoadVolume() {
		return roadVolume;
	}
	public void setRoadVolume(RoadVolume roadVolume) {
		this.roadVolume = roadVolume;
	}

	// roadSpeed
	public RoadSpeed getRoadSpeed() {
		return roadSpeed;
	}
	public void setRoadSpeed(RoadSpeed roadSpeed) {
		this.roadSpeed = roadSpeed;
	}

	// volumeTotal
	public int getVolumeTotal() {
		return volumeTotal;
	}
	public void setVolumeTotal(int volumeTotal) {
		this.volumeTotal = volumeTotal;
	}
	
	// volumeAvg
	public double getVolumeAvg() {
		return volumeAvg;
	}
	public void setVolumeAvg(double volumeAvg) {
		this.volumeAvg = volumeAvg;
	}

	// speedAvg
	public double getSpeedAvg() {
		return speedAvg;
	}
	public void setSpeedAvg(double speedAvg) {
		this.speedAvg = speedAvg;
	}
	// end getters and setters
	
	private int calcVolumeTotal() {
		String data;
		data = this.roadVolume.getFileData(); // filled with the sensor data, comma separated
		String[] sensorData = data.split(",");
		ArrayList<Integer> sensorDataNums= new ArrayList<>();
		for (String s : sensorData) {
			sensorDataNums.add(Integer.parseInt(s));
		}
		int sum = 0;
		for (int thing : sensorDataNums) {
			sum += thing;
		}
		return sum;
		
	}
	private double calcVolumeAvg() {
		int num = this.calcVolumeTotal();
		double avg = num / 4;
		return avg;
	}
	private double calcSpeedAvg() {
		double avg = this.roadSpeed.getSpeedSensor1()+this.roadSpeed.getSpeedSensor2();
		return avg;
	}
}
