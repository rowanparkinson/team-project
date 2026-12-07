package use_case.import_image;

/**
 * Input data for an online image returned by Unsplash.
 */
public class ImportOnlineImageInputData {
    private final String photoId;
    private final String projectId;

    public ImportOnlineImageInputData(String photoId, String projectId) {
        this.photoId = photoId;
        this.projectId = projectId;
    }

    String getProjectId() {
        return this.projectId;
    }

    String getPhotoId() {
        return this.photoId;
    }
}
