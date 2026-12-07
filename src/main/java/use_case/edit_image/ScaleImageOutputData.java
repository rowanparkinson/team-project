package use_case.edit_image;

import java.awt.image.BufferedImage;

/**
 * Output data for a successful image scale.
 */
public class ScaleImageOutputData {
    private final String imageId;
    private final BufferedImage image;

    public ScaleImageOutputData(String imageId, BufferedImage image) {
        this.imageId = imageId;
        this.image = image;
    }

    public String getImageId() {
        return this.imageId;
    }

    public BufferedImage getImage() {
        return this.image;
    }

}
