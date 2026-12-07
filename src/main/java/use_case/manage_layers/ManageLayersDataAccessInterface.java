package use_case.manage_layers;

import entity.Project;

/**
 * DAO interface for the Manage Layers use case.
 */
public interface ManageLayersDataAccessInterface {
    Project getProject(String projectId);
}
