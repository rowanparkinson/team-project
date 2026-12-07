package use_case.edit_image;

/**
 * Input boundary for moving and scaling images.
 */
public interface EditImageInputBoundary {

    void move(EditImageInputData inputData);

    void scale(EditImageInputData inputData);
}
