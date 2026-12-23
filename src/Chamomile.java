import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.geom.AffineTransform;

public class Chamomile extends SceneObject {
    private static final Color CENTER_COLOR = new Color(255, 215, 0);
    private static final int PETAL_COUNT = 8;

    public Chamomile(int x, int y) {
        super(x, y);
    }

    @Override
    public void draw(Graphics2D g2d) {
        int x = getX();
        int y = getY();

        AffineTransform oldTransform = g2d.getTransform();
        g2d.translate(x, y);

        g2d.setColor(Color.WHITE);
        for (int i = 0; i < PETAL_COUNT; i++) {
            g2d.rotate(2 * Math.PI / PETAL_COUNT);
            g2d.fillOval(-6, -22, 12, 28);
        }

        g2d.setTransform(oldTransform);

        g2d.setColor(CENTER_COLOR);
        g2d.fillOval(x - 12, y - 12, 24, 24);
    }
}