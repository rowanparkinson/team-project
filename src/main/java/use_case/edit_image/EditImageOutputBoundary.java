package use_case.edit_image;

/**
 * Output boundary for presenting the results of image move and scale operations.
 */
public interface EditImageOutputBoundary {

    void prepareSuccessView(MoveImageOutputData outputData);

    void prepareSuccessView(ScaleImageOutputData outputData);

    void prepareFailView(String errorMessage);
}
