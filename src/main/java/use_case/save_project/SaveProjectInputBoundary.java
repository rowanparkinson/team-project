package use_case.save_project;

/**
 * DAO interface for the save project use case.
 */
public interface SaveProjectInputBoundary {

    void execute(SaveProjectInputData inputData);
}
