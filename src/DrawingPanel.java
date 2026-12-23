import javax.swing.JPanel;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.util.ArrayList;
import java.util.List;

public class DrawingPanel extends JPanel {
    private final List<Drawable> sceneObjects;

    public DrawingPanel(int width, int height) {
        setPreferredSize(new Dimension(width, height));
        this.sceneObjects = new ArrayList<>();
        initScene(width, height);
    }

    private void initScene(int width, int height) {
        sceneObjects.add(new LandscapeBackground(width, height));
    }
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        for (Drawable obj : sceneObjects) {
            obj.draw(g2d);
        }
    }
}