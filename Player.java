import greenfoot.*;

public class Player extends Actor
{
    private int speed = 5;
    private Trash carriedTrash = null;
    private int animationCounter = 0;
    private boolean animationToggle = false;
    
    public Player(){
        setImage("Walk_f.gif");
        GreenfootImage image = getImage();
        image.scale(96, 96);
    }

    public void act() {
        movePlayer();
        carryTrash();
        handleSpaceAction();
        moveImage();
    }

    public void movePlayer() {
        if (Greenfoot.isKeyDown("left")) {
            setLocation(getX() - speed, getY());
        }

        if (Greenfoot.isKeyDown("right")) {
            setLocation(getX() + speed, getY());
        }

        if (getX() < 20) {
            setLocation(20, getY());
        }

        if (getX() > getWorld().getWidth() - 20) {
            setLocation(getWorld().getWidth() - 20, getY());
        }
    }
    
    public void handleSpaceAction() {
        String key = Greenfoot.getKey();

        if (!"space".equals(key)) {
            return;
        }

        if (carriedTrash == null) {
            pickUpTrash();
        } else {
            dropTrash();
        }
    }

    public void pickUpTrash() {
        Trash trash = (Trash)getOneIntersectingObject(Trash.class);

        if (trash != null) {
            carriedTrash = trash;
            trash.setCarried(true);
        }
    }

    public void dropTrash() {
        Bin bin = (Bin)getOneIntersectingObject(Bin.class);

        if (bin == null) {
            return;
        }

        World world = getWorld();

        if (carriedTrash.getRecycleType().equals(bin.getType())) {
            Greenfoot.playSound("Ding.wav");
        
            if (getWorld() instanceof GameWorld) {
                ((GameWorld)getWorld()).updateScore(10);
                ((GameWorld)getWorld()).showFeedback("+10 POINTS",Color.GREEN);
            }
        
            if (getWorld() instanceof Level2World) {
                ((Level2World)getWorld()).updateScore(10);
                ((Level2World)getWorld()).showFeedback("+10 POINTS",Color.GREEN);
            }
        
        } else {
            Greenfoot.playSound("negative_sound2.wav");
        
            if (getWorld() instanceof GameWorld) {
                ((GameWorld)getWorld()).updateScore(-5);
                ((GameWorld)getWorld()).showFeedback("-5 POINTS",Color.RED);
            }
        
            if (getWorld() instanceof Level2World) {
                ((Level2World)getWorld()).updateScore(-5);
                ((Level2World)getWorld()).showFeedback("-5 POINTS",Color.RED);
            }
            
        }

        getWorld().removeObject(carriedTrash);
        carriedTrash = null;
    }
    
    public void carryTrash() {
        if (carriedTrash != null) {
            carriedTrash.followPlayer(this);
        }
    }
    
    public void moveImage(){
        animationCounter++;

        if (Greenfoot.isKeyDown("left")) {
    
            if (animationCounter % 10 == 0) {
    
                animationToggle = !animationToggle;
            }
    
            if (animationToggle) {
                setImage("sprite_1.png");
            } else {
                setImage("sprite_3.png");
            }
        } 
        else if (Greenfoot.isKeyDown("right")) {
    
            if (animationCounter % 10 == 0) {
    
                animationToggle = !animationToggle;
            }
    
            if (animationToggle) {
                setImage("sprite_1.png");
            } else {
                setImage("sprite_3.png");
            }
        } 
        else {
    
            setImage("sprite_0.png");
        }
    
        getImage().scale(96, 96);
    }
}