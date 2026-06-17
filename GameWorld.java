import greenfoot.*;

/**
 * Write a description of class GameWorld here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class GameWorld extends World
{

    private int spawnTimer = 0;
    private int score = 0;
    
    private int timer = 45;
    private int timerCounter = 0;
    private GreenfootSound music;
    
    
    private Actor feedbackActor;
    private int feedbackTimer = 0;
    
    public GameWorld()
    {    
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(800, 600, 1); 
        
        music = new GreenfootSound("airship.mp3");
        music.playLoop();
        
        setBackground("city1.png");
        Player player = new Player();
        
        addObject(player, 400, 500);
        showText("LEVEL 1", 80, 30);
        
        addObject(new Bin("plastic"), 150, 560);
        addObject(new Bin("paper"), 400, 560);
        addObject(new Bin("glass"), 650, 560);
        showText("PLASTIC", 150, 590);
        showText("PAPER", 400, 590);
        showText("GLASS", 650, 590);
        showText("Score: 0", 700, 30);
        showText("Time: 60", 700, 60);
    }
    
    public void act() {

        spawnTrash();
        updateTimer();
        handleFeedback();
    }
    
    public void spawnTrash() {

    spawnTimer++;

    if (spawnTimer > 50) {

        int randomX = Greenfoot.getRandomNumber(getWidth());

        int random = Greenfoot.getRandomNumber(3);

        if (random == 0) {
            addObject(new Trash("paperTrash", "paper"), randomX, 0);
        }

        if (random == 1) {
            addObject(new Trash("glassTrash", "glass"), randomX, 0);
        }

        if (random == 2) {
            addObject(new Trash("plasticTrash", "plastic"), randomX, 0);
        }

        spawnTimer = 0;
    }
}
    public void updateScore(int points) {

    score += points;

    showText("Score: " + score, 700, 30);
}
    public void updateTimer() {

    timerCounter++;

    if (timerCounter >= 60) {

        timer--;

        timerCounter = 0;

        showText("Time: " + timer, 700, 60);
    }

    if (timer <= 0) {
        music.stop();

        if (score >= 70) {

            Greenfoot.setWorld(new GameOverWorld(score, true));

        } else {

            Greenfoot.setWorld(new GameOverWorld(score, false));
        }
    }
}
    public void handleFeedback(){
        
        if (feedbackTimer > 0) {

        feedbackTimer--;

    } else {

        if (feedbackActor != null) {

            removeObject(feedbackActor);

            feedbackActor = null;
        }
    }
}
    public void showFeedback(String text, Color color) {

        if (feedbackActor != null) {
        removeObject(feedbackActor);
        }
    
        feedbackActor = new Actor() {};
    
        GreenfootImage image = new GreenfootImage(text, 28, color, new Color(0,0,0,0));
    
        feedbackActor.setImage(image);
    
        addObject(feedbackActor, 400, 120);
    
        feedbackTimer = 60;
}
}
