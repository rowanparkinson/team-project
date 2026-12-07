package use_case.save_project;

/**
 * Input data for the save project use case, includes the current project ID.
 */
public class SaveProjectInputData {
    private final String projectId;

    public SaveProjectInputData(String projectId) {
        this.projectId = projectId;
    }

    public String getProjectId() {
        return projectId;
    }
}
