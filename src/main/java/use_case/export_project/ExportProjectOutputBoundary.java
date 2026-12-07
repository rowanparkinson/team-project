package use_case.export_project;

/**
 * Output boundary for the export project use case.
 */
public interface ExportProjectOutputBoundary {

    void prepareSuccessView(ExportProjectOutputData outputData);

    void prepareFailView(String errorMessage);
}