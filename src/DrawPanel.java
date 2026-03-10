import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.List;
import javax.imageio.ImageIO;
import javax.swing.*;

public class DrawPanel extends JPanel implements SimulationObserver {

    private final List<? extends Renderable> renderables;
    private final java.util.Map<String, BufferedImage> images = new java.util.HashMap<>();

    BufferedImage volvoWorkshopImage;
    Point volvoWorkshopPoint;

    public DrawPanel(int x, int y, List<? extends Renderable> renderables,List<WorkShop<? extends Car>> workshops) {

        this.renderables = renderables;

        int workshopX = workshops.get(0).getXPosition();
        int workshopY = workshops.get(0).getYPosition();
        this.volvoWorkshopPoint = new Point(workshopX, workshopY);

        this.setDoubleBuffered(true);
        this.setPreferredSize(new Dimension(x, y));
        this.setBackground(Color.green);

        try {
            for (Renderable r : renderables) {
                String file = r.getModelName().replaceAll("\\s+", "");
                BufferedImage img = ImageIO.read(
                    DrawPanel.class.getResourceAsStream("pics/" + file + ".jpg")
                );
                images.put(r.getModelName(), img);
            }

            volvoWorkshopImage = ImageIO.read(
                DrawPanel.class.getResourceAsStream("pics/VolvoBrand.jpg")
            );
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        for (Renderable r : renderables) {
            BufferedImage img = images.get(r.getModelName());
            if (img == null) continue;

            int x = (int) Math.round(r.getX());
            int y = (int) Math.round(r.getY());

            g.drawImage(img, x, y, null);
        }

        g.drawImage(volvoWorkshopImage, volvoWorkshopPoint.x, volvoWorkshopPoint.y, null);
    }
    @Override
    public void onSimulationUpdated() {
        repaint();
    }
}