import greenfoot.*;

public class Level2World extends World
{
    private int spawnTimer = 0;
    private int score = 0;

    private int timer = 30;
    private int timerCounter = 0;
    private GreenfootSound music;
    private Actor feedbackActor;
    private int feedbackTimer = 0;


    public Level2World()
    {
        super(800, 600, 1);

        setBackground("city2_dark.png");
        music = new GreenfootSound("airship.mp3");
        music.playLoop();

        Player player = new Player();

        addObject(player, 400, 500);

        addObject(new Bin("plastic"), 150, 560);
        addObject(new Bin("paper"), 400, 560);
        addObject(new Bin("glass"), 650, 560);

        showText("LEVEL 2", 80, 30);

        showText("Score: 0", 700, 30);

        showText("Time: 45", 700, 60);

        showText("PLASTIC", 150, 595);
        showText("PAPER", 400, 595);
        showText("GLASS", 650, 595);
    }

    public void act()
    {
        spawnTrash();

        updateTimer();
        handleFeedback();
    }

    public void spawnTrash()
    {
        spawnTimer++;

        if (spawnTimer > 25)
        {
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

    public void updateTimer()
    {
        timerCounter++;

        if (timerCounter >= 60)
        {
            timer--;

            timerCounter = 0;

            showText("Time: " + timer, 700, 60);
        }

        if (timer <= 0)
        {
            music.stop();
            Greenfoot.setWorld(new FinalWinWorld(score));

        }
    }

    public void updateScore(int points)
    {
        score += points;

        showText("Score: " + score, 700, 30);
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