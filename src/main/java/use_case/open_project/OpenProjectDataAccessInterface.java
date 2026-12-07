package use_case.open_project;

import entity.Project;
import java.io.IOException;
import java.util.List;

/**
 * DAO interface for the open project use case.
 */
public interface OpenProjectDataAccessInterface {

    List<SavedProjectSummary> listSavedProjects() throws IOException;

    Project loadSavedProject(String projectId) throws IOException;

    void setCurrentProject(Project project);
}
