package interface_adapter.canvas;

public interface DrawnLayer {

    /**
     * Returns the unique identifier of the layer.
     */
    String getLayerId();

    /**
     * Returns whether the layer is visible.
     */
    boolean isVisible();
}
