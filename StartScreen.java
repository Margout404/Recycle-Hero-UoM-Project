import greenfoot.*;

public class StartScreen extends World
{
    private GreenfootSound music;
    
    public StartScreen()
    {    
        super(800, 600, 1);
        music = new GreenfootSound("airship.mp3");
        music.playLoop();

        setBackground("city1.png");

        showText("RECYCLE HERO", 400, 120);

        showText("Sort trash into the correct bins", 400, 220);

        showText("Move with LEFT and RIGHT arrows", 400, 270);

        showText("Press SPACE to pick and drop trash", 400, 320);

        showText("Reach 70 points to unlock LEVEL 2", 400, 390);

        showText("Press SPACE to Start", 400, 500);
        
        showText("+10 Correct Recycling", 400, 420);

        showText("-5 Wrong Bin", 400, 450);
        
        getBackground().setColor(new Color(0,0,0,80));
        
        getBackground().fillRect(0,0,getWidth(),getHeight());
    }

    public void act()
    {
        if (Greenfoot.isKeyDown("space"))
        {
            Greenfoot.setWorld(new GameWorld());
            music.stop();
        }
    }
}