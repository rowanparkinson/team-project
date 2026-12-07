package use_case.export_project;

/**
 * Input boundary for the export project use case.
 */
public interface ExportProjectInputBoundary {
    void execute(ExportProjectInputData inputData);
}