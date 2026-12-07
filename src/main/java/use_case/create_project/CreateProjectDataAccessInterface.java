package use_case.create_project;

import entity.Project;

/**
 * Interface for accessing and managing the currently active project
 * during project creation.
 */
public interface CreateProjectDataAccessInterface {

    void setCurrentProject(Project project);
}
