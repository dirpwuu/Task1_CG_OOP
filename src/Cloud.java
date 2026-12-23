import java.awt.Color;
import java.awt.Graphics2D;

public class Cloud extends SceneObject {
    public Cloud(int x, int y) {
        super(x, y);
    }

    @Override
    public void draw(Graphics2D g2d) {
        int x = getX();
        int y = getY();

        g2d.setColor(Color.WHITE);
        g2d.fillOval(x, y, 100, 60);
        g2d.fillOval(x + 30, y - 20, 80, 70);
        g2d.fillOval(x + 70, y + 10, 90, 50);
    }
}