package use_case.open_project;

/**
 * Stores a summary of a saved project, including its ID and name.
 */
public class SavedProjectSummary {
    private final String id;
    private final String name;

    public SavedProjectSummary(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
