package use_case.import_image;

/**
 * Input boundary for the import image use case.
 */
public interface ImportImageInputBoundary {

    void execute(ImportImageInputData inputData);

    void execute(ImportOnlineImageInputData inputData);
}
