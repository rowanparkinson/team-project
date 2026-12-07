package use_case.export_project;

/**
 * Input data for exporting a project, including its exported path.
 */
public class ExportProjectOutputData {
    private final String exportedPath;

    public ExportProjectOutputData(String exportedPath) {
        this.exportedPath = exportedPath;
    }

    public String getExportedPath() {
        return exportedPath;
    }
}