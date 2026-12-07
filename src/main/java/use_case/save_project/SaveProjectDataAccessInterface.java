package use_case.save_project;

import entity.Project;
import java.io.IOException;

/**
 * DAO interface for the save project use case.
 */
public interface SaveProjectDataAccessInterface {

    Project getProject(String projectId);

    boolean needsSaving(String projectId);

    void writeProject(Project project) throws IOException;

    /**
     * Marks the specified project as saved.
     *
     * @param projectId the ID of the project to mark as saved
     */
    void markSaved(String projectId);

    /**
     * Marks the specified project as having unsaved changes.
     *
     * @param projectId the ID of the project to mark as dirty
     */
    void markDirty(String projectId);
}
