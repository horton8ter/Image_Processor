import java.awt.image.BufferedImage;
import java.awt.Color;
import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import javax.imageio.ImageIO;
import javax.swing.JFileChooser;;

public class ImageProcessor {

	//This will be the class where actions are conducted upon an image
	// the first operation will be pixel sorting.
	/*
	public Pixel[] sort(BufferedImage image) {
		
	}*/
	
	public static void main(String[] args) {

		//If the image is successfully opened, 
		try {
			String userHome = System.getProperty("user.home");
			JFileChooser input = new JFileChooser(userHome+File.separator+"Pictures");

		int result=input.showOpenDialog(null);
		if (result==JFileChooser.APPROVE_OPTION) {
			
			File selected= new File(input.getSelectedFile().getAbsolutePath());
			BufferedImage image;
			image= ImageIO.read(selected);
			//todo- get the dimensions
			/*
			int inc = 0;
			try {
			    int h = image.getHeight();
			    int w = image.getWidth();
			    System.out.println("Image Dimensions: " + w + "x" + h + " (Total Expected: " + (w * h) + ")");
			    
			    int[] temp = new int[h * w];
			    
			    for (int y = 0; y < h; y++) {
			        for (int x = 0; x < w; x++) {
			            temp[inc] = image.getRGB(x, y);
			            inc++;
			        }
			    }
			    System.out.println("Loop completed successfully. Final count: " + inc);
			} catch (Exception e) {
			    System.err.println("Loop crashed at inc = " + inc);
			    e.printStackTrace();
			}
			*/
			
			int h=image.getHeight();
			int w=image.getWidth();
			Pixel[] temp=new Pixel[h*w];
			int inc=0;
				for (int y =0;y<h;y++) {
					for (int x=0;x<w;x++) {
						int val=image.getRGB(x, y);
						Color c=new Color(val);
						temp[inc]=new Pixel(c.getRed(),c.getGreen(),c.getBlue());
						inc++;
					}
				}
				PixelSorter.quickSort(temp, 0, temp.length-1);
				//System.out.println(inc);
				BufferedImage sortedImage = new BufferedImage(w, h, BufferedImage.TYPE_INT_RGB);
				
				//make sure to use TYPE_INT_RGB and not ARGB, the A for transparency value will keep it from being written as a jpg. Since jpg has no transparency value, it will fail silently
				int count=0;
				int turn=0; //turn is the position tracking point of where the traversal turns.
				for(int col=0;col<h;col++) {
				for(int row=0;row<w;row++) {
				    if (turn >= w) {
				        break;
				    }
					if(row+turn==w-1) {
						int d=turn;
						
						while(d<h) {
						Color color= new
								  Color(temp[count].getRed(), temp[count].getGreen(), temp[count].getBlue());
						 sortedImage.setRGB(row, d, color.getRGB()); count++;
						 d++;
						}
							turn++;
						
						break;
					}else {
						Color color= new
								  Color(temp[count].getRed(), temp[count].getGreen(), temp[count].getBlue());
						 sortedImage.setRGB(row, col, color.getRGB()); count++;
					}
				}
				}
				/*
				 * for(int b=0;b<h;b++) { for(int a=0;a<w;a++) { Color color= new
				 * Color(temp[count].getRed(), temp[count].getGreen(), temp[count].getBlue());
				 * sortedImage.setRGB(a, b, color.getRGB()); count++; } }
				 */
				
				System.out.println();
				
			//create a loop that iterates through the image, stuffing rgb values per pixel(create pixel class) into an array.
			//Sort the array (make the comparators) WIP
			//Output the array
			//the imageObserver utilization may allow me a decent way to provide the animation to view changes to the image as it is sorted later.
			//Consider that or similar animation options
            

                // 1. Get the original filename (e.g., "kermit.jpg")
                String originalName = input.getSelectedFile().getName();
                
                // 2. Remove the extension to get just the base name (e.g., "kermit")
                String baseName = originalName;
                int dotIndex = originalName.lastIndexOf('.');
                if (dotIndex > 0) {
                    baseName = originalName.substring(0, dotIndex);
                }
                
                // 3. Generate a safe timestamp (Format: YearMonthDay-HourMinuteSecond)
                //LocalDateTime now = LocalDateTime.now();
                //DateTimeFormatter formatter = DateTimeFormatter.ofPattern("ss-SSS");
                //String timestamp = now.format(formatter);
                
                // 4. Combine into the final dynamic filename
                //String newFileName = baseName + "-sorted-" + timestamp + ".jpg";
                
                // 5. Create output file path
                //File output = new File("C:\\Users\\\\OneDrive\\Desktop\\Outputs\\" + newFileName);
                //File inputDir = selected.getParentFile();

                String targetBaseName = baseName + "-sorted";
                //File output = new File(inputDir, targetBaseName + ".jpg");
                
				File outputDir = new File(selected.getParentFile(), "Outputs");
				if (!outputDir.exists()) {
    			outputDir.mkdirs(); // Creates the subfolder if it doesn't exist
				}

				File output = new File(outputDir, targetBaseName + ".jpg");
				
                
                //String desktopPath = "C:\\Users\\X_5\\OneDrive\\Desktop\\Outputs\\";
                //String targetBaseName = baseName + "-sorted";
                
                //File output = new File(desktopPath + targetBaseName + ".jpg");
                int fileCounter = 1;
                
                while (output.exists()) {
                    // If file exists, append an underscore and the counter (e.g., kermit-sorted20260627-214500_1.jpg)
                    output = new File(outputDir + targetBaseName + "_" + fileCounter + ".jpg");
                    fileCounter++;
                }
                
                boolean success = ImageIO.write(sortedImage, "jpg", output);
            if (success) {
                System.out.println("Saved successfully to: " + output.getAbsolutePath());
            } else {
                System.out.println("No appropriate writer found for format 'jpg'");
            }
        }
		} catch(Exception e) {
			e.printStackTrace();
		}
		
		//BufferedImage image;
//		try {
//			image = ImageIO.read(input);
//			
//			System.out.println(image.getHeight());
//			File output= new File("C:\\Users\\X_5\\OneDrive\\Desktop\\kermit2.jpeg");
//			ImageIO.write(image,"jpg",output);
//		} catch (IOException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
		
		

		
	}

}
