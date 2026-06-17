import greenfoot.*;

public class FinalWinWorld extends World
{
    
    private GreenfootSound loseSound;
    private GreenfootSound winsound;
    
    public FinalWinWorld(int finalScore)
    {
        super(800, 600, 1);

        setBackground("city2_dark.png");

        showText("YOU SAVED THE CITY!", 400, 200);
        winsound = new GreenfootSound("Win sound.wav");
        winsound.play();

        showText("Final Score: " + finalScore, 400, 300);

        showText("Press SPACE for Home Screen", 400, 450);
    }

    public void act()
    {
        if (Greenfoot.isKeyDown("space"))
        {
            Greenfoot.setWorld(new StartScreen());
        }
    }
}