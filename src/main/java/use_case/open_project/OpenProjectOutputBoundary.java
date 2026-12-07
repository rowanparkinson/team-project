package use_case.open_project;

import java.util.List;

/**
 * Output boundary for the open project use case.
 */
public interface OpenProjectOutputBoundary {

    void prepareProjectListView(List<SavedProjectSummary> projects);

    void prepareSuccessView(OpenProjectOutputData outputData);

    void prepareFailView(String message);
}
