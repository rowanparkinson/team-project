package use_case.create_project;

/**
 * Output boundary for presenting the result of the create project use case.
 */
public interface CreateProjectOutputBoundary {

    void prepareSuccessView(CreateProjectOutputData outputData);

    void prepareFailView(String errorMessage);
}
