package de.tum.cit.aet.pse;

import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;

/*
 ✅ Intrinsic (shared) →
name, speed, and image
These belong to the type of vehicle — all Morty cars share the same name, speed, and image.

✅ Extrinsic (external / unique) →
positionX and positionY
These change for every individual “car on the track.” They are not stored in the flyweight object (Vehicle) — instead, they’re passed in when calling methods like moveCar(currentX, currentY, newX, newY).
 */
public abstract class Vehicle {

  private String name;
  private int speed;
  private BufferedImage image;

  public Vehicle(String name, int speed) {
    this.name = name;
    this.speed = speed;

    try {
      File file;
      if (name.equals("Morty")) {
        file = new File("resources/Mechanical_Morty.png");
      } else {
        file = new File("resources/Rick_angry.png");
      }
      this.image = ImageIO.read(file);

    } catch (IOException e) {
      e.printStackTrace();
    }
  }

  void setName(String name) {
    this.name = name;
  }

  void setSpeed(int speed) {
    this.speed = speed;
  }

  void setImage(BufferedImage image) {
    this.image = image;
  }

  public String getName() {
    return name;
  }

  public int getSpeed() {
    return speed;
  }

  public BufferedImage getImage() {
    return image;
  }

  public abstract void moveCar(int currentX, int currentY, int newX, int newY);



	//TODO Implement the intrinsic attributes of the flyweight objects
	//TODO Provide a constructor with the intrinsic values

	// TODO Uncomment the following code and put it AT THE END of your constructor
	/*
      	try {
            File file;
          	if (name.equals("Morty")) {
              file = new File("resources/Mechanical_Morty.png");
            } else {
              file = new File("resources/Rick_angry.png");
            }
            this.image = ImageIO.read(file);
        } catch (IOException e) {
           e.printStackTrace();
        }
     */


	// TODO Set up a get method for the intrinsic values of the flyweight objects
}
