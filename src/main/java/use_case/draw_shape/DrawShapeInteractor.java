package use_case.draw_shape;

import entity.Layer;
import entity.Project;
import entity.Shape;
import entity.ShapeType;
import java.util.ArrayList;
import java.util.List;
import use_case.undo_redo.CreateLayerCommand;
import use_case.undo_redo.EditHistory;

/**
 * The Draw Shape Interactor. Draws the chosen shape on the canvas as a new layer,
 * at the position and size the user dragged out.
 */
public class DrawShapeInteractor implements DrawShapeInputBoundary {

    private final DrawShapeDataAccessInterface projectDataAccessObject;
    private final DrawShapeOutputBoundary drawShapePresenter;
    private final EditHistory editHistory;

    public DrawShapeInteractor(DrawShapeDataAccessInterface drawShapeDataAccessInterface,
                               DrawShapeOutputBoundary drawShapeOutputBoundary,
                               EditHistory editHistory) {
        this.projectDataAccessObject = drawShapeDataAccessInterface;
        this.drawShapePresenter = drawShapeOutputBoundary;
        this.editHistory = editHistory;
    }

    @Override
    public void execute(DrawShapeInputData drawShapeInputData) {
        final Project project = projectDataAccessObject.getCurrentProject();
        final ShapeType type = parseShapeType(drawShapeInputData.getShapeType());
        final Double width = parseWidth(drawShapeInputData.getWidth());

        if (project == null) {
            drawShapePresenter.prepareFailView("No project is open.");
        } else if (type == null) {
            drawShapePresenter.prepareFailView("Please choose a circle, square, star or heart.");
        } else if (width == null) {
            drawShapePresenter.prepareFailView("Width must be a positive number.");
        } else if (drawShapeInputData.getSize() <= 0) {
            drawShapePresenter.prepareFailView("Shape size must be positive.");
        } else {
            try {
                final String name = "Layer " + (project.getCanvas().getLayers().size() + 1);
                final Shape shape = new Shape(name, type, drawShapeInputData.getColour(), width,
                        drawShapeInputData.getSize());
                shape.centreAt(drawShapeInputData.getCentreX(), drawShapeInputData.getCentreY());

                CreateLayerCommand command = new CreateLayerCommand(project.getCanvas(), shape);
                editHistory.execute(command);

                final List<String> layerNames = new ArrayList<>();
                for (Layer layer : project.getCanvas().getLayers()) {
                    layerNames.add(layer.getName());
                }

                final DrawShapeOutputData drawShapeOutputData = new DrawShapeOutputData(
                        shape.getLayerId(), shape.getType().name(), shape.getColour(),
                        shape.getWidth(), shape.getSize(), shape.getX(), shape.getY(),
                        shape.isVisible(), layerNames);
                drawShapePresenter.prepareSuccessView(drawShapeOutputData);
            } catch (IllegalArgumentException ex) {
                drawShapePresenter.prepareFailView(ex.getMessage());
            }
        }
    }

    /**
     * Return the shape type.
     */
    private static ShapeType parseShapeType(String shapeType) {
        if (shapeType == null) {
            return null;
        }
        try {
            return ShapeType.valueOf(shapeType.trim().toUpperCase());
        } catch (IllegalArgumentException ex) {
            return null;
        }
    }

    /**
     * Return the given width as a number.
     */
    private static Double parseWidth(String width) {
        if (width == null) {
            return null;
        }
        try {
            final double value = Double.parseDouble(width.trim());
            return value > 0 ? value : null;
        } catch (NumberFormatException ex) {
            return null;
        }
    }
}
