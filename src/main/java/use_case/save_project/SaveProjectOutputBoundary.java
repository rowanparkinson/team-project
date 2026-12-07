package use_case.save_project;

/**
 * Output boundary for the save project use case.
 */
public interface SaveProjectOutputBoundary {

    void prepareSuccessView(SaveProjectOutputData outputData);

    void prepareFailView(String errorMessage);
}
