package use_case.search_for_image;

import java.awt.image.BufferedImage;
import java.util.List;

/**
 * DAO interface for the search for image use case.
 */
public interface SearchForImageDataAccessInterface {

    /**
     * Searches for images matching the given query.
     */
    List<SearchImageResult> searchForImages(String query);

    /**
     * Retrieves details for the specified online photo.
     */
    String[] getPhotoDetails(String photoId);

    /**
     * Tracks a photo download using its download location.
     */
    void trackDownload(String downloadLocation);

    /**
     * Downloads an image from the specified URL.
     */
    BufferedImage downloadImage(String imageUrl);
}
