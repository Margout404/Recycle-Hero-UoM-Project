import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Trash here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Trash extends Actor
{
    private int speed = 3;
    private boolean carried = false;
    private String type;
    private String recycleType;
    

    public Trash(String imageName, String recycleType) {

        this.recycleType = recycleType;

        setImage(imageName + ".png");

        GreenfootImage image = getImage();
        image.scale(48, 48);
    }

    public void act() {

        fall();
    }

    public void fall() {
        
        if (getWorld() == null) {
        return;
        }
        
        if (carried) {
            return;
        }
        
        setLocation(getX(), getY() + speed);

        
        if (getY() > getWorld().getHeight()-10) {
            getWorld().removeObject(this);
        }
    }
    
    public void followPlayer(Player player) {

    setLocation(player.getX(), player.getY() - 50);
    }
    public void setCarried(boolean carried) {
    this.carried = carried;
    }
    
    public String getRecycleType(){
        return recycleType;
    }
}
