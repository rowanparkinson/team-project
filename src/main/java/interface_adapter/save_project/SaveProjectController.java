package interface_adapter.save_project;

import use_case.save_project.SaveProjectInputBoundary;
import use_case.save_project.SaveProjectInputData;

/**
 * Controller for saving the current state of a project.
 */
public class SaveProjectController {
    private final SaveProjectInputBoundary interactor;

    public SaveProjectController(SaveProjectInputBoundary interactor) {
        this.interactor = interactor;
    }

    public void execute(String projectId) {
        SaveProjectInputData inputData = new SaveProjectInputData(projectId);
        interactor.execute(inputData);
    }
}
