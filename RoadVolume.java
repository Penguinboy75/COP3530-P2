package pack;
import java.util.Date;
/*
 * RoadVolume class
 * holds the volume sensor data
 */
public class RoadVolume {
	private Date date;
	private String time;
	private int volumeSensor1; 
	private int volumeSensor2;
	private int volumeSensor3;
	private int volumeSensor4;

	// RoadVolume constructor
	RoadVolume(Date date, String time, int volumeSensor1, int volumeSensor2, int volumeSensor3, int volumeSensor4) {
		this.date=date;
		this.time=time;
		this.volumeSensor1=volumeSensor1;
		this.volumeSensor2=volumeSensor2;
		this.volumeSensor3=volumeSensor3;
		this.volumeSensor4=volumeSensor4;
	} // end RoadVolume constructor
	

	public String getFileData() {
		// should return the volume data, comma separated
		String ret = "";
		ret = ret+Integer.toString(volumeSensor1);
		ret = ret+",";
		ret = ret+Integer.toString(volumeSensor2);
		ret = ret+",";
		ret = ret+Integer.toString(volumeSensor3);
		ret = ret+",";
		ret = ret+Integer.toString(volumeSensor4);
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
	// volumeSensor1
	public int getVolumeSensor1() {
		return this.volumeSensor1;
	}
	public void setVolumeSensor1(int volumeSensor1) {
		this.volumeSensor1 = volumeSensor1;
	}
	// volumeSensor2
	public int getVolumeSensor2() {
		return this.volumeSensor2;
	}
	public void setVolumeSensor2(int volumeSensor2) {
		this.volumeSensor2 = volumeSensor2;
	}
	// volumeSensor3
	public int getVolumeSensor3() {
		return this.volumeSensor3;
	}
	public void setVolumeSensor3(int volumeSensor3) {
		this.volumeSensor3 = volumeSensor3;
	}
	// volumeSensor4
	public int getVolumeSensor4() {
		return this.volumeSensor4;
	}
	public void setVolumeSensor4(int volumeSensor4) {
		this.volumeSensor4 = volumeSensor4;
	}
	
	
}
