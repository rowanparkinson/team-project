package use_case.search_for_image;

/**
 * Output Boundary for the search for image use case.
 */
public interface SearchForImageOutputBoundary {

    void prepareSuccessView(SearchForImageOutputData outputData);

    void prepareFailView(String errorMessage);
}
