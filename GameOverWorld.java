import greenfoot.*;

public class GameOverWorld extends World
{
    private boolean levelUnlocked;
    private GreenfootSound loseSound;
    private GreenfootSound winsound;

    public GameOverWorld(int finalScore, boolean levelUnlocked)
    {
        super(800, 600, 1);

        this.levelUnlocked = levelUnlocked;

        setBackground("city2_dark.png");

        if (levelUnlocked) {
            winsound = new GreenfootSound("Win sound.wav");
            winsound.play();

            showText("CONGRATULATIONS!", 400, 180);

            showText("You unlocked LEVEL 2!", 400, 240);

            showText("Final Score: " + finalScore, 400, 320);

            showText("Press ENTER for LEVEL 2", 400, 420);

        } else {
    

            showText("GAME OVER", 400, 200);

            showText("Final Score: " + finalScore, 400, 300);
            
        }

        showText("Press SPACE for Home Screen", 400, 500);
    }

    public void act()
    {
        if (Greenfoot.isKeyDown("space")) {

            Greenfoot.setWorld(new StartScreen());
        }

        if (levelUnlocked && Greenfoot.isKeyDown("enter")) {

            Greenfoot.setWorld(new Level2World());
        }
    }
}