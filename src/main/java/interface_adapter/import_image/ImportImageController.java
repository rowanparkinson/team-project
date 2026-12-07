package interface_adapter.import_image;

import java.io.File;
import use_case.import_image.ImportImageInputBoundary;
import use_case.import_image.ImportImageInputData;
import use_case.import_image.ImportOnlineImageInputData;

/**
 * Controller for importing images from local files or online sources.
 */
public class ImportImageController {

    private final ImportImageInputBoundary importImageUseCaseInteractor;

    public ImportImageController(ImportImageInputBoundary importImageUseCaseInteractor) {
        this.importImageUseCaseInteractor = importImageUseCaseInteractor;
    }

    public void execute(File selectedFile, String currentProjectId) {
        ImportImageInputData inputData = new ImportImageInputData(selectedFile, currentProjectId);
        importImageUseCaseInteractor.execute(inputData);
    }

    public void execute(String photoId, String currentProjectId) {
        ImportOnlineImageInputData inputData =
                new ImportOnlineImageInputData(photoId, currentProjectId);
        importImageUseCaseInteractor.execute(inputData);
    }
}
