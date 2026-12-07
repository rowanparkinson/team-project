package entity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * A drawing layer containing an ordered collection of strokes.
 */
public class Drawing extends Layer {
    private final List<Stroke> strokes = new ArrayList<>();

    /**
     * Creates an empty drawing layer with the specified name.
     */
    public Drawing(String name) {
        super(name);
    }

    /**
     * Reconstructs a drawing from specified parameters.
     */
    public Drawing(String layerId, String name, int x, int y) {
        super(layerId, name, x, y);
    }

    public String getDrawingId() {
        return getLayerId();
    }

    public List<Stroke> getStrokes() {
        return Collections.unmodifiableList(strokes);
    }

    /**
     * Adds a stroke to this Drawing.
     */
    public void addStroke(Stroke stroke) {
        if (stroke == null) {
            throw new IllegalArgumentException("Stroke cannot be null");
        }
        strokes.add(stroke);
    }

    public boolean removeStroke(Stroke stroke) {
        return strokes.remove(stroke);
    }

    /**
     * Removes all strokes from this drawing.
     */
    public void clear() {
        strokes.clear();
    }

    public boolean isEmpty() {
        return strokes.isEmpty();
    }
}
