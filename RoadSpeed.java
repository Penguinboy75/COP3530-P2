package pack;

import java.util.Date;
/*
 * RoadSpeed class
 * holds the Speed sensor data
 */
public class RoadSpeed {
	private Date date;
	private String time;
	private double speedSensor1;
	private double speedSensor2;
	// end variable declarations
	
	// RoadSpeed constructor
	RoadSpeed(Date date, String time, double speedSensor1, double speedSensor2) {
		this.date=date;
		this.time=time;
		this.speedSensor1=speedSensor1;
		this.speedSensor2=speedSensor2;
	} // end RoadSpeed constructor
	
	// begin methods
	
	public String getFileData() {
		String ret = "";
		ret = ret+Double.toString(speedSensor1);
		ret = ret+",";
		ret = ret+Double.toString(speedSensor2);
		return ret;
	}
	// date
	public Date getDate() {
		return this.date;
	}
	public void setDate(Date date) {
		this.date = date;
	}
	// time
	public String getTime() {
		return this.time;
	}
	public void setTime(String time) {
		this.time = time;
	}
	// speedSensor1
	public double getSpeedSensor1() {
		return this.speedSensor1;
	}
	public void setSpeedSensor1(double speedSensor1) {
		this.speedSensor1 = speedSensor1;
	}
	// speedSensor2
	public double getSpeedSensor2() {
		return this.speedSensor2;
	}
	public void setSpeedSensor2(double speedSensor2) {
		this.speedSensor2 = speedSensor2;
	}
	
	
}
