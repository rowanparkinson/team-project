package use_case.export_project;

import entity.*;

import java.awt.AlphaComposite;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Path2D;
import java.awt.geom.Point2D;
import java.awt.geom.Rectangle2D;
import java.awt.image.BufferedImage;
import java.util.List;

/**
 * Renders a Canvas (background + visible layers) into a single BufferedImage.
 */
public class CanvasRenderer {

    public BufferedImage render(Canvas canvas) {
        BufferedImage result = new BufferedImage(
                canvas.getWidth(), canvas.getHeight(), BufferedImage.TYPE_INT_ARGB);
        Graphics2D g = result.createGraphics();
        g.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g.setColor(Color.decode(canvas.getBackgroundColor()));
        g.fillRect(0, 0, canvas.getWidth(), canvas.getHeight());

        // Only line that depends on the stacking convention: index 0 = bottom, last = top.
        List<Layer> bottomToTop = canvas.getLayers();

        for (Layer layer : bottomToTop) {
            if (!layer.isVisible()) {
                continue;
            }
            g.setComposite(AlphaComposite.getInstance(
                    AlphaComposite.SRC_OVER, (float) layer.getTransparency()));

            if (layer instanceof Image) {
                Image image = (Image) layer;
                g.drawImage(image.getEditedImage(), image.getX(), image.getY(), null);
            } else if (layer instanceof Drawing) {
                drawStrokes(g, (Drawing) layer);
            } else if (layer instanceof Shape) {
                drawShape(g, (Shape) layer);
            }
        }
        g.dispose();
        System.out.println("Canvas dimensions: "
                + canvas.getWidth() + " x " + canvas.getHeight());

        System.out.println("Rendered dimensions: "
                + result.getWidth() + " x " + result.getHeight());
        return result;
    }

    private void drawStrokes(Graphics2D g, Drawing drawing) {
        for (Stroke stroke : drawing.getStrokes()) {
            List<Point2D.Double> points = stroke.getPoints();
            if (points.isEmpty()) {
                continue;
            }
            double width = stroke.getWidth();
            g.setColor(Color.decode(stroke.getColour()));

            if (points.size() == 1) {
                Point2D.Double p = points.get(0);
                g.fill(new Ellipse2D.Double(p.x - width / 2, p.y - width / 2, width, width));
                continue;
            }

            Path2D.Double path = new Path2D.Double();
            path.moveTo(points.get(0).x, points.get(0).y);
            for (int i = 1; i < points.size(); i++) {
                path.lineTo(points.get(i).x, points.get(i).y);
            }
            g.setStroke(new BasicStroke((float) width,
                    BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            g.draw(path);
        }
    }

    private void drawShape(Graphics2D g, Shape shape) {
        g.setColor(Color.decode(shape.getColour()));
        g.setStroke(new BasicStroke(
                (float) shape.getWidth(),
                BasicStroke.CAP_ROUND,
                BasicStroke.JOIN_ROUND
        ));

        double x = shape.getX();
        double y = shape.getY();
        double size = shape.getSize();

        switch (shape.getType()) {
            case CIRCLE:
                g.draw(new Ellipse2D.Double(x, y, size, size));
                break;

            case SQUARE:
                g.draw(new Rectangle2D.Double(x, y, size, size));
                break;

            case STAR:
                g.draw(createStar(x, y, size));
                break;

            case HEART:
                g.draw(createHeart(x, y, size));
                break;

            default:
                break;
        }
    }

    private Path2D.Double createStar(double x, double y, double size) {
        Path2D.Double star = new Path2D.Double();

        double centreX = x + size / 2;
        double centreY = y + size / 2;
        double outerRadius = size / 2;
        double innerRadius = outerRadius * 0.4;

        for (int i = 0; i < 10; i++) {
            double radius = (i % 2 == 0) ? outerRadius : innerRadius;
            double angle = Math.PI * i / 5 - Math.PI / 2;

            double pointX = centreX + radius * Math.cos(angle);
            double pointY = centreY + radius * Math.sin(angle);

            if (i == 0) {
                star.moveTo(pointX, pointY);
            } else {
                star.lineTo(pointX, pointY);
            }
        }

        star.closePath();
        return star;
    }

    private Path2D.Double createHeart(double x, double y, double size) {
        Path2D.Double heart = new Path2D.Double();

        heart.moveTo(x + size / 2, y + size * 0.9);
        heart.curveTo(
                x - size * 0.2, y + size * 0.5,
                x + size * 0.1, y - size * 0.1,
                x + size / 2, y + size * 0.25
        );
        heart.curveTo(
                x + size * 0.9, y - size * 0.1,
                x + size * 1.2, y + size * 0.5,
                x + size / 2, y + size * 0.9
        );

        heart.closePath();
        return heart;
    }
}