import org.code.theater.*;
import org.code.media.*;

public class ThisYear extends Scene {

  // Variables (instance & static)
private String[] newImages;
  private static int numImages;
  // Constuctor
   /*
    iterates through newImages textfile and assigns each image to an
    element value in an array. Counts num of images.
   */
  public ThisYear() {
  newImages = FileReader.toStringArray("thisYearImages.txt");
numImages= newImages.length;
  }

  /**
   * Top level drawScene method. Prints the image first and pauses for a few
   seconds to allow the viewer to see the image. Then prints a caption box to 
   describe the image and pauses again for a few seconds. It then clears and moves
   on to the next image set.
   */
  public void drawScene() {
     drawBanner("These are MY GOALS FOR 2026!!!!", 50, 22);
    clear("white");
drawImage(newImages[1],0 , 0, getWidth());//uses get width to ensure the image does not appear smushed or distorted.
    pause(2.0);
    drawCaptionBox(50, 22, 300, 100, "Let's get another championship!");
    pause(3.0);
    drawImage(newImages[2],0 , 0, getWidth());//uses get width to ensure the image does not appear smushed or distorted.
    pause(2.0);
    drawCaptionBox(50, 22, 300, 100, "5 on my AP Tests!");
      pause(3.0);
    drawImage(newImages[3],0 , 0, getWidth());//uses get width to ensure the image does not appear smushed or distorted.
    pause(2.0);
    drawCaptionBox(50, 22, 300, 100, "Read a book a month!");
    pause(3.0);
    drawImage(newImages[4],0 , 0, getWidth());//uses get width to ensure the image does not appear smushed or distorted.
    pause(2.0);
    drawCaptionBox(50, 22, 300, 100, "Dont judge people! Be nice! ");
    pause(3.0);
clear("white");
         drawBanner("LETS HAVE A GREAT YEAR!!!", 50, 22);
        grow("64634bf644ea290c3bbf033f_86.png", 200 , 200, 50);



  }
   /*
    returns the number of images
    in the thisYearImages.txt file.
   */
  public static int getNumImages(){
  return numImages;
  }
   /*
    getter method that returns the 
    url of the image
   */
  public String getImageName(int i){
    String name = newImages[i];
    return name;
  }
  
  /**
   * Increases the size of the image to make a "zooming" effect
   */
  public void grow(String image, int xPos, int yPos, int size) {
    while (size < 400) {
      clear("white");
      drawImage(image, xPos, yPos, size);
      pause(0.1);

      size += 20;
      xPos -= 10;
      yPos -= 10;

      
    }
  
  }
  //makes a text banner that moves across the screen.
   public void drawBanner(String text, int yPos, int textSize) {
    setTextHeight(textSize);

    int xPos = 400; // start on right side of screen
    int textWidth = getEstimateLengthInPixels(text, textSize);

    while (xPos > -textWidth) {
      clear("white"); // can change to different color or image
      
      drawText(text, xPos, yPos);
      pause(0.1); // this is the fastest it can be, can slow down
      
      xPos -= 10; // shift over by 10px, can change
    }
  }
    /**
   * Helper method, estimates the with of text in pixels
   */
  public static int getEstimateLengthInPixels(String text, int textSize) {
    // the average width per character at size 22 is ~15px, which is about 70%
    double avgWidthPerChar = 0.7 * textSize;
    // add 15% buffer to overestimate
    return (int) (text.length() * avgWidthPerChar * 1.15);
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
  
}