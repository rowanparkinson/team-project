package entity;

import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/**
 * Represents a freehand drawing stroke with a colour, width, and collection of points.
 * Supports adding points and moving the entire stroke.
 */
public class Stroke {
    private final String strokeId = UUID.randomUUID().toString();
    private final String colour; // hex code
    private final double width;
    private final List<Point2D.Double> points = new ArrayList<>();

    /**
     * Creates a stroke with the specified colour and width.
     *
     * @param colour the stroke colour as a six-digit hex string
     * @param width the stroke width
     * @throws IllegalArgumentException if the colour is invalid or the width is not positive
     */
    public Stroke(String colour, double width) {
        if (colour == null || !colour.matches(
                "#[0-9A-Fa-f]{6}")) { // the string represents hex code
            throw new IllegalArgumentException("Colour must be a hex string like #FF0000");
        }
        if (width <= 0) {
            throw new IllegalArgumentException("Width must be positive");
        }
        this.colour = colour.toUpperCase();
        this.width = width;
    }

    /**
     * Adds a point to the stroke.
     *
     * @param x the x-coordinate of the point
     * @param y the y-coordinate of the point
     */
    public void addPoint(double x, double y) {
        points.add(new Point2D.Double(x, y));
    }

    /**
     * Moves all points in the stroke by the specified offsets.
     *
     * @param dx the horizontal displacement
     * @param dy the vertical displacement
     */
    public void moveBy(double dx, double dy) {
        for (Point2D.Double p : points) {
            p.x += dx;
            p.y += dy;
        }
    }

    public String getStrokeId() {
        return strokeId;
    }

    public String getColour() {
        return colour;
    }

    public double getWidth() {
        return width;
    }

    /**
     * Returns an unmodifiable list of copies of the stroke's points.
     *
     * @return an unmodifiable list of point copies
     */
    public List<Point2D.Double> getPoints() {
        List<Point2D.Double> copies = new ArrayList<>();
        for (Point2D.Double p : points) {
            copies.add(new Point2D.Double(p.x, p.y));
        }
        return Collections.unmodifiableList(copies);
    }
}