package use_case.create_project;

/**
 * Output data for a successfully created project.
 */
public class CreateProjectOutputData {
    private final String projectId;
    private final String projectName;
    private final int width;
    private final int height;

    public CreateProjectOutputData(
            String projectId,
            String projectName,
            int width,
            int height) {
        this.projectId = projectId;
        this.projectName = projectName;
        this.width = width;
        this.height = height;
    }

    public String getProjectId() {
        return projectId;
    }

    public String getProjectName() {
        return projectName;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }
}