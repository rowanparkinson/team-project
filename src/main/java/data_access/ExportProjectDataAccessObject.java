package data_access;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import use_case.export_project.ExportProjectDataAccessInterface;

/**
 * DAO for the export project use case.
 */
public class ExportProjectDataAccessObject implements ExportProjectDataAccessInterface {

    @Override
    public void savePng(BufferedImage image, File destination) throws IOException {
        if (!ImageIO.write(image, "png", destination)) {
            throw new IOException("No PNG writer available.");
        }
    }
}