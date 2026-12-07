package use_case.import_image;

/**
 * Output boundary for the import image use case.
 */
public interface ImportImageOutputBoundary {

    void prepareSuccessView(ImportImageOutputData outputData);

    void prepareFailView(String errorMessage);
}
