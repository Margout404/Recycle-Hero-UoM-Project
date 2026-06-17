import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Bin here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Bin extends Actor
{
    private String type;

    public Bin(String type) {

        this.type = type;

        setImage(type + "Bin.png");

        GreenfootImage image = getImage();
        image.scale(72, 72);
    }

    public String getType() {
        return type;
    }
}
