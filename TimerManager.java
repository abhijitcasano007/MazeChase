import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;

public class TimerManager {
    private int timeLeft = 90; // seconds
    private final Timeline timeline;
    private final GamePanel panel;

    public TimerManager(GamePanel panel) {
        this.panel = panel;
        this.timeline = new Timeline(new KeyFrame(Duration.seconds(1), e -> tick()));
        timeline.setCycleCount(Timeline.INDEFINITE);
    }

    public void startCountdown() {
        panel.updateTimer(timeLeft);  // show the starting time right away
        timeline.play();
    }

    public void stop() {
        timeline.stop();
    }

    private void tick() {
        timeLeft--;
        panel.updateTimer(timeLeft);
        panel.redraw();
        if (timeLeft <= 0) {
            stop();
            panel.setGameOver(true);
            panel.showGameOverMessage();
        }
    }
} // End of TimerManager.java