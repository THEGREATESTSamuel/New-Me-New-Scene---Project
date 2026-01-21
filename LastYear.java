import org.code.theater.*;
import org.code.media.*;

public class LastYear extends Scene {

  // Variables (instance & static)
private String[] images;
  private static int numImages;
  
  
  // Constuctor
 /*
    iterates through images textfile and assigns each image to an
    element value in an array. Counts num of images.
   */
  public LastYear() {
images = FileReader.toStringArray("lastYearImages.txt");
    numImages = images.length;
  }
      

  /**
   * Top level drawScene method. Creates caption boxes and describes
   each image, which are displayed after. 
   */
  public void drawScene(){
        drawBanner("This is an overview of MY 2025", 50, 22);
    drawCaptionBox(50, 22, 300, 100, "The first picture is one of my brother after his haircut");
    pause(3.0);
    drawCaptionBox(50, 22, 300, 100, "The second is an image of my dog, Maya.");
        pause(3.0);
        clear("white");

    drawCaptionBox(50, 22, 300, 100, "The third is a picture of my family in San Francisco.");
        pause(3.0);
        clear("white");

    drawCaptionBox(50, 22, 300, 100, " The fourth is an image of");
    pause(2.0);
        clear("white");

     drawCaptionBox(50, 22, 300, 100, "the Chatsworth Basketball State Finalist team,");
        pause(2.0);
clear("white");
        drawCaptionBox(50, 22, 300, 100, "which I was honored to be a part of.");
    pause(2.0);
        clear("white");

    drawImages(images);
  }

  /*
 this method iterates through every image in the image.txt file, and 
 then displays them on screen.
  */
  
public void drawImages(String[] IMAGES){
  for(int i = 0; i <IMAGES.length; i++){
    if(IMAGES.length == 0){ //if the images array is empty, it will print a sade face, meaning that they have no images.
      drawImage("a-sad-emoticor-with-a-sad-face-free-vector.jpg", 0 , 0,getWidth());
    }
    drawImage(IMAGES[i],0 , 0, getWidth());
    pause(2.0);
    clear("white");
  }
}
   /*
    getter method that returns the 
    url of the image
   */
   public String getImageName(int i){
    String name = images[i];
    return name;
  }
 /*
    returns the number of images
    in the lastYearImages.txt file.
   */
  public static int getNumImages(){
  return numImages;
  }
 /*
    creates a caption box that can be filled 
    with text. 
   */
    public void drawCaptionBox(int xPos, int yPos, int width, int height, String text) {
    // shadow box, 5px offset
    setFillColor("black");
    drawRectangle(xPos + 5, yPos + 5, width, height);
    
    // front box
    setFillColor("white");
    drawRectangle(xPos, yPos, width, height);

    // text style (adjust to fit style/size)
    setTextStyle(Font.SERIF, FontStyle.BOLD);
    setTextColor("black");
    int fontSize = 11;
    setTextHeight(fontSize);

    // drawing text (adjust offsets)
    int xLinePos = xPos + 10;
    int yLinePos = yPos + fontSize;
      drawText(text, xLinePos, yLinePos);

  }
  
    /**
   * Draws text coming in from right side of screen to left, 
   * Text should all leave screen based on calculator of help method
   */
  public void drawBanner(String text, int yPos, int textSize) {
    setTextHeight(textSize);

    int xPos = 400; // start on right side of screen
    int textWidth = getEstimateLengthInPixels(text, textSize);

    while (xPos > -textWidth) {
      clear("white"); // can change to different color or image
      // drawImage("michael.jpg", 100 , 50, 200);
      
      drawText(text, xPos, yPos);
      pause(0.1); // this is the fastest it can be, can slow down
      
      xPos -= 10; // shift over by 10px, can change
    }
  }

  /**
   * Helper method, estimates the width of text in pixels
   */
  public static int getEstimateLengthInPixels(String text, int textSize) {
    // the average width per character at size 22 is ~15px, which is about 70%
    double avgWidthPerChar = 0.7 * textSize;
    // add 15% buffer to overestimate
    return (int) (text.length() * avgWidthPerChar * 1.15);
  }
}