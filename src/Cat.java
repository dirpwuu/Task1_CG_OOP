import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Stroke;

public class Cat extends SceneObject {
    private static final Color CAT_GRAY = new Color(145, 145, 145);
    private static final Color DARK_GRAY = new Color(100, 105, 110);
    private static final Color DARK_BROWN = new Color(50, 45, 40);
    private static final Color BLUSH_PINK = new Color(255, 170, 185);

    public Cat(int x, int y) {
        super(x, y);
    }

    @Override
    public void draw(Graphics2D g2d) {
        Stroke oldStroke = g2d.getStroke();
        int headX = getX();
        int headY = getY();

        drawEars(g2d, headX, headY);
        drawHead(g2d, headX, headY);
        drawBlush(g2d, headX, headY);
        drawEyes(g2d, headX, headY);
        drawMouth(g2d, headX, headY);
        drawWhiskers(g2d, headX, headY);

        g2d.setStroke(oldStroke);
    }

    private void drawEars(Graphics2D g2d, int headX, int headY) {
        g2d.setColor(CAT_GRAY);
        g2d.fillPolygon(
                new int[]{headX + 20, headX + 70, headX + 10},
                new int[]{headY + 60, headY + 15, headY - 5}, 3);
        g2d.fillPolygon(
                new int[]{headX + 220, headX + 170, headX + 230},
                new int[]{headY + 60, headY + 15, headY - 5}, 3);

        g2d.setColor(DARK_GRAY);
        g2d.fillPolygon(
                new int[]{headX + 30, headX + 60, headX + 25},
                new int[]{headY + 45, headY + 20, headY + 10}, 3);
        g2d.fillPolygon(
                new int[]{headX + 210, headX + 180, headX + 215},
                new int[]{headY + 45, headY + 20, headY + 10}, 3);
    }

    private void drawHead(Graphics2D g2d, int headX, int headY) {
        g2d.setColor(CAT_GRAY);
        g2d.fillOval(headX, headY, 240, 200);
    }

    private void drawBlush(Graphics2D g2d, int headX, int headY) {
        g2d.setColor(BLUSH_PINK);
        g2d.fillOval(headX + 40, headY + 100, 40, 15);
        g2d.fillOval(headX + 160, headY + 100, 40, 15);
    }

    private void drawEyes(Graphics2D g2d, int headX, int headY) {
        g2d.setColor(DARK_BROWN);
        g2d.fillOval(headX + 70, headY + 90, 15, 15);
        g2d.fillOval(headX + 155, headY + 90, 15, 15);
    }

    private void drawMouth(Graphics2D g2d, int headX, int headY) {
        g2d.setColor(DARK_BROWN);
        g2d.setStroke(new BasicStroke(6, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2d.drawPolyline(
                new int[]{headX + 105, headX + 120, headX + 135},
                new int[]{headY + 110, headY + 95, headY + 110}, 3);
    }

    private void drawWhiskers(Graphics2D g2d, int headX, int headY) {
        g2d.setColor(DARK_BROWN);
        g2d.setStroke(new BasicStroke(6, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

        g2d.drawLine(headX + 15, headY + 95, headX + 45, headY + 95);
        g2d.drawLine(headX + 10, headY + 110, headX + 43, headY + 105);
        g2d.drawLine(headX + 20, headY + 125, headX + 45, headY + 115);

        g2d.drawLine(headX + 225, headY + 95, headX + 195, headY + 95);
        g2d.drawLine(headX + 230, headY + 110, headX + 197, headY + 105);
        g2d.drawLine(headX + 220, headY + 125, headX + 195, headY + 115);
    }
}