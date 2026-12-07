package entity;

import java.awt.*;
import java.awt.geom.Area;
import java.awt.geom.Path2D;
import java.awt.geom.Point2D;
import java.awt.image.BufferedImage;
import java.util.List;

/**
 * An image layer containing an original image and an editable copy.
 * Supports storing image paths and updating the edited image.
 */
public class Image extends Layer {

    private final BufferedImage originalImage;
    private BufferedImage editedImage;
    private final String originalImagePath;
    private String editedImagePath;

    /**
     * Creates an Image with the specified name, file path, and image.
     * Initializes both the original and edited images as copies of the source.
     */
    public Image(String name, String originalImagePath,
                 BufferedImage originalImage) {

        super(name);

        this.originalImagePath = originalImagePath;
        this.editedImagePath = originalImagePath;
        this.originalImage = copyImage(originalImage);
        this.editedImage = copyImage(originalImage);
    }

    /**
     * Reconstructs an Image with its existing ID, name, position, and image data.
     */
    public Image(String id, String name, int x, int y, String originalImagePath,
                 BufferedImage originalImage) {

        super(id, name, x, y);

        this.originalImagePath = originalImagePath;
        this.editedImagePath = originalImagePath;
        this.originalImage = copyImage(originalImage);
        this.editedImage = copyImage(originalImage);
    }

    private BufferedImage copyImage(BufferedImage sourceImage) {
        BufferedImage copy = new BufferedImage(
                sourceImage.getWidth(),
                sourceImage.getHeight(),
                BufferedImage.TYPE_INT_ARGB
        );

        Graphics2D graphics = copy.createGraphics();
        graphics.drawImage(sourceImage, 0, 0, null);
        graphics.dispose();

        return copy;
    }


    public BufferedImage getEditedImage() {
        return editedImage;
    }

    public void setEditedImage(BufferedImage editedImage) {
        this.editedImage = editedImage;
    }

}
