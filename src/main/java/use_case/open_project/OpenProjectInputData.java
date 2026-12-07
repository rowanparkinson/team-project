package use_case.open_project;

/**
 * Input data for the open project use case, including the projectId.
 */
public class OpenProjectInputData {
    private final String projectId;

    public OpenProjectInputData(String projectId) {
        this.projectId = projectId;
    }

    public String getProjectId() {
        return projectId;
    }
}
