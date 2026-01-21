import org.code.theater.*;

public class TheaterRunner {
  public static void main(String[] args) {

    // Create scene objects
    LastYear lastYear = new LastYear();
    ThisYear thisYear = new ThisYear();
    // Call top level methods
    

    lastYear.drawScene();
    thisYear.drawScene();
//plays scenes in order.
    Theater.playScenes(lastYear, thisYear);
    
  }
}