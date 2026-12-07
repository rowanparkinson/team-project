package use_case.export_project;

import java.io.File;

/**
 * Input data for exporting a project, including its ID and destination file.
 */
public class ExportProjectInputData {
    private final String projectId;
    private final File destination;

    public ExportProjectInputData(String projectId, File destination) {
        this.projectId = projectId;
        this.destination = destination;
    }

    public String getProjectId() {
        return projectId;
    }

    public File getDestination() {
        return destination;
    }
}
