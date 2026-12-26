
public class Pixel implements Comparable<Pixel>{
	private int red;
	private int green;
	private int blue;
	
	public Pixel() {
		this.red=0;
		this.green=0;
		this.blue=0;
	}
	public Pixel(int r, int g, int b) {
		this.red=r;
		this.green=g;
		this.blue=b;
	}
	
	public int compareTo(Pixel p) {
		//basic, hard coded method to sort. I use the values R, G, B in order or precedence to handle ties
		if(this.green>p.getGreen()){
			return 1;
		}else if(this.green>p.getGreen()) {
			return -1;
		}
		if(this.red<p.getRed()) {
			return -1;
		}else if(this.red>p.getRed()) {
			return 1;
		}
		if(this.blue<p.getBlue()) {
			return -1;
		}else if(this.blue>p.getBlue()) {
			return 1;
		}
		return 0;
		
	}
	
	public void setRed(int red) {
		this.red=red;
	}
	public void setGreen(int green) {
		this.green=green;
	}
	public void setBlue(int blue) {
		this.blue=blue;
	}

	public int getRed() {
		return red;
	}
	
	public int getGreen() {
		return green;
	}
	public int getBlue() {
		return blue;
	}

}
