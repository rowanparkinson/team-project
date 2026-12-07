package use_case.export_project;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

/**
 * Interface for exporting project images to files.
 */
public interface ExportProjectDataAccessInterface {

    void savePng(BufferedImage image, File destination) throws IOException;
}