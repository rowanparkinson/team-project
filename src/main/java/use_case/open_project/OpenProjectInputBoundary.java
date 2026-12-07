package use_case.open_project;

/**
 * Input boundary for the open project use case.
 */
public interface OpenProjectInputBoundary {

    void refreshProjects();

    void execute(OpenProjectInputData inputData);
}
