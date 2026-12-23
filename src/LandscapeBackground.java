import java.awt.Color;
import java.awt.Graphics2D;

public class LandscapeBackground implements Drawable {
    private static final Color SKY_COLOR = new Color(135, 206, 235);
    private static final Color GRASS_COLOR = Color.decode("#2E8B57");
    private static final int HORIZON_Y = 400;

    private final int width;
    private final int height;

    public LandscapeBackground(int width, int height) {
        this.width = width;
        this.height = height;
    }

    @Override
    public void draw(Graphics2D g2d) {
        g2d.setColor(SKY_COLOR);
        g2d.fillRect(0, 0, width, height);

        g2d.setColor(GRASS_COLOR);
        g2d.fillRect(0, HORIZON_Y, width, height - HORIZON_Y);
    }
}