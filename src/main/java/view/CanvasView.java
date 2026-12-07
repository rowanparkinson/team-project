package view;

import interface_adapter.ViewManagerModel;
import interface_adapter.canvas.CanvasState;
import interface_adapter.canvas.CanvasViewModel;
import interface_adapter.canvas.CanvasViewModelListener;
import interface_adapter.colour_palette.ColourPaletteViewModel;
import interface_adapter.colour_palette.GeneratePaletteController;
import interface_adapter.colour_palette.SavePaletteController;
import interface_adapter.draw_shape.DrawShapeController;
import interface_adapter.draw_shape.DrawShapeViewModel;
import interface_adapter.edit_image.EditImageController;
import interface_adapter.export_project.ExportProjectController;
import interface_adapter.free_draw.FreeDrawController;
import interface_adapter.free_draw.FreeDrawViewModel;
import interface_adapter.home.HomeViewModel;
import interface_adapter.import_image.ImportImageController;
import interface_adapter.manage_layers.ManageLayersController;
import interface_adapter.move_shape.MoveShapeController;
import interface_adapter.move_stroke.MoveStrokeController;
import interface_adapter.publish_project.PublishProjectController;
import interface_adapter.save_project.SaveProjectController;
import interface_adapter.search_for_image.SearchForImageController;
import interface_adapter.search_for_image.SearchForImageViewModel;
import interface_adapter.undo_redo.UndoRedoController;
//import interface_adapter.save_project.SaveProjectController;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import javax.swing.*;
import javax.swing.filechooser.FileNameExtensionFilter;

/**
 * Main canvas view that displays the project canvas and handles
 * user interactions with canvas tools and controls.
 */
public class CanvasView extends JPanel implements ActionListener, CanvasViewModelListener {

    private interface_adapter.save_project.SaveProjectController saveProjectController;
    private Runnable homeAction = () -> {};

    public void setHomeAction(Runnable action) {
        homeAction = action;
    }

    private static final int SIDEBAR_WIDTH = 240;
    private static final int PALETTE_SIZE = 6;
    private static final int SWATCH_SIZE = 52;
    private static final Dimension TOOL_BUTTON_SIZE = new Dimension(100, 28);

    // Shape tool options
    private static final String[] SHAPES = {"Circle", "Square", "Star", "Heart"};
    private final JPopupMenu shapeMenu = new JPopupMenu();

    // Width tool option
    private static final int[] WIDTHS = {1, 2, 3, 5, 8, 12, 20};
    private static final int DEFAULT_WIDTH = 3;
    private final JButton widthButton = new JButton();
    private final JPopupMenu widthMenu = new JPopupMenu();

    private final CanvasViewModel canvasViewModel;
    private final SearchForImageViewModel searchViewModel;
    private final FreeDrawViewModel freeDrawViewModel;
    private final DrawShapeViewModel drawShapeViewModel;
    private final ColourPaletteViewModel colourPaletteViewModel;

    private GeneratePaletteController generatePaletteController = null;
    private SavePaletteController savePaletteController = null;
    private ImportImageController importImageController = null;
    private SearchForImageController searchForImageController = null;
    private PublishProjectController publishProjectController = null;
    private UndoRedoController undoRedoController = null;
    private EditImageController editImageController = null;
    // private SaveProjectController saveProjectController = null;

    // The Create Colour Palette window, while it's open
    private ColourPaletteDialogView paletteDialog;
    private ManageLayersController manageLayersController = null;
    private ExportProjectController exportProjectController = null;

    // Main panels
    private final JPanel topPanel = new JPanel();
    private final JPanel toolbarPanel = new JPanel();
    private final JPanel sidebarPanel = new JPanel();
    private final JPanel bottomPanel = new JPanel();
    private final DrawingPanel canvasPanel;

    // Top bar
    private final JButton homeButton = new JButton("Home");
    private final JLabel titleLabel = new JLabel();
    private final JButton undoButton = new JButton("Undo");
    private final JButton redoButton = new JButton("Redo");

    // Toolbar
    private final ButtonGroup toolGroup = new ButtonGroup();
    private final JButton importButton = new JButton("Import");
    private final JButton searchButton = new JButton("Search");
    private final JToggleButton selectButton = new JToggleButton("Select");
    private final JToggleButton drawButton = new JToggleButton("Draw");
    private final JToggleButton shapeButton = new JToggleButton("Shape ▾");

    // Sidebar
    private final DefaultListModel<String> layerModel = new DefaultListModel<>();
    private final JList<String> layerList = new JList<>(layerModel);
    private final JPanel paletteColoursPanel = new JPanel();
    private final List<ColourSwatchButton> paletteButtons = new ArrayList<>();
    private final JButton createPaletteButton = new JButton("Create Colour Palette");
    private final JButton toggleVisibilityButton = new JButton("Toggle Visibility");
    private final JButton deleteLayerButton = new JButton("Delete Layer");

    // Bottom bar
    private final JButton exportButton = new JButton("Export");
    private final JButton saveButton = new JButton("Save");
    private final JButton publishButton = new JButton("Publish");
    private final ViewManagerModel viewManagerModel;


    /**
     * Creates the canvas view and initializes its panels, listeners, and view models.
     */
    public CanvasView(CanvasViewModel canvasViewModel,
                      FreeDrawViewModel freeDrawViewModel,
                      DrawShapeViewModel drawShapeViewModel,
                      ColourPaletteViewModel colourPaletteViewModel,
                      SearchForImageViewModel searchViewModel,
                      ViewManagerModel viewManagerModel) {
        this.canvasViewModel = canvasViewModel;
        this.freeDrawViewModel = freeDrawViewModel;
        this.drawShapeViewModel = drawShapeViewModel;
        this.colourPaletteViewModel = colourPaletteViewModel;
        this.searchViewModel = searchViewModel;
        this.viewManagerModel = viewManagerModel;

        // Show the saved palette in the sidebar as soon as it's saved
        colourPaletteViewModel.addListener(this::updatePaletteSwatches);
        canvasViewModel.addListener(this);

        this.canvasPanel = new DrawingPanel(canvasViewModel, freeDrawViewModel, drawShapeViewModel);
        freeDrawViewModel.addListener(() ->
                updateLayerList(freeDrawViewModel.getState().getLayerNames()));
        drawShapeViewModel.addListener(() ->
                updateLayerList(drawShapeViewModel.getState().getLayerNames()));

        setLayout(new BorderLayout());

        createCenterPanel();
        createTopPanel();
        createToolbarPanel();
        createSidebarPanel();
        createBottomPanel();

        add(topPanel, BorderLayout.NORTH);
        add(toolbarPanel, BorderLayout.WEST);
        add(sidebarPanel, BorderLayout.EAST);
        add(bottomPanel, BorderLayout.SOUTH);

        initializeActionListeners();
    }

    private void createCenterPanel() {
        CanvasState currentState = canvasViewModel.getState();

        canvasPanel.setBackground(currentState.getCanvasColour());
        canvasPanel.updateCanvasSize();

        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.add(canvasPanel);

        JScrollPane canvasScrollPane = new JScrollPane(wrapper);
        add(canvasScrollPane, BorderLayout.CENTER);
    }

    private void createTopPanel() {
        topPanel.setLayout(new BorderLayout());

        JPanel leftPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        leftPanel.add(homeButton);

        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        rightPanel.add(undoButton);
        rightPanel.add(redoButton);

        final CanvasState currentState = canvasViewModel.getState();
        titleLabel.setText(currentState.getTitle());
        titleLabel.setFont(titleLabel.getFont().deriveFont(Font.BOLD, 24f));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 45, 0, 0));

        topPanel.add(leftPanel, BorderLayout.WEST);
        topPanel.add(titleLabel, BorderLayout.CENTER);
        topPanel.add(rightPanel, BorderLayout.EAST);
    }

    private void createToolbarPanel() {
        toolGroup.add(selectButton);
        toolGroup.add(drawButton);
        toolGroup.add(shapeButton);
        selectButton.setSelected(true);

        toolbarPanel.setLayout(new BoxLayout(toolbarPanel, BoxLayout.Y_AXIS));

        // stays the same width no matter which shape's name is shown on the Shape button (layout)
        for (AbstractButton button : new AbstractButton[] {selectButton, drawButton, shapeButton,
            importButton, searchButton}) {
            button.setPreferredSize(TOOL_BUTTON_SIZE);
            button.setMinimumSize(TOOL_BUTTON_SIZE);
            button.setMaximumSize(TOOL_BUTTON_SIZE);
            button.setAlignmentX(Component.LEFT_ALIGNMENT);
            toolbarPanel.add(button);
        }

        // Shape tool options
        for (String shape : SHAPES) {
            JMenuItem item = new JMenuItem(shape);
            item.addActionListener(e -> chooseShape(shape));
            shapeMenu.add(item);
        }
        toolbarPanel.add(Box.createVerticalStrut(10));

        // Width size title
        JLabel widthLabel = new JLabel("Width size");
        widthLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
        widthLabel.setBorder(BorderFactory.createEmptyBorder(0, 4, 4, 0));
        toolbarPanel.add(widthLabel);

        // Width dropdown, each option shows a line of that thickness
        for (int width : WIDTHS) {
            JMenuItem item = new JMenuItem(width + " px", new LineWidthIcon(width));
            item.addActionListener(e -> chooseWidth(width));
            widthMenu.add(item);
        }
        widthButton.setToolTipText("Line width for Draw and Shape");
        widthButton.setPreferredSize(TOOL_BUTTON_SIZE);
        widthButton.setMinimumSize(TOOL_BUTTON_SIZE);
        widthButton.setMaximumSize(TOOL_BUTTON_SIZE);
        widthButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        toolbarPanel.add(widthButton);
        chooseWidth(DEFAULT_WIDTH);
    }

    private void createBottomPanel() {
        bottomPanel.setLayout(new FlowLayout(FlowLayout.RIGHT));

        bottomPanel.add(exportButton);
        bottomPanel.add(saveButton);
        bottomPanel.add(publishButton);
    }

    private void createSidebarPanel() {
        sidebarPanel.setLayout(new BorderLayout(0, 15));
        sidebarPanel.setBorder(
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        );
        // A fixed width (a new palette or long layer names will not resize the sidebar)
        sidebarPanel.setPreferredSize(new Dimension(SIDEBAR_WIDTH, 0));
        sidebarPanel.setMinimumSize(new Dimension(SIDEBAR_WIDTH, 0));

        layerList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        if (!GraphicsEnvironment.isHeadless()) {
            layerList.setDragEnabled(true);
        }
        layerList.setDropMode(DropMode.INSERT);

        JPanel layerButtonsPanel = new JPanel(new GridLayout(1, 2, 5, 0));
        layerButtonsPanel.add(toggleVisibilityButton);
        layerButtonsPanel.add(deleteLayerButton);

        JPanel layersPanel = new JPanel(new BorderLayout());
        JLabel layersLabel = new JLabel("Layers");
        layersPanel.add(layersLabel, BorderLayout.NORTH);
        layersPanel.add(new JScrollPane(layerList), BorderLayout.CENTER);
        layersPanel.add(layerButtonsPanel, BorderLayout.SOUTH);

        // 6 colour swatches (in 2 rows of 3)
        paletteColoursPanel.setLayout(new GridLayout(2, 3, 8, 8));
        for (int i = 0; i < PALETTE_SIZE; i++) {
            ColourSwatchButton colourButton = new ColourSwatchButton(SWATCH_SIZE);
            colourButton.setEnabled(false);
            paletteButtons.add(colourButton);
            paletteColoursPanel.add(colourButton);
        }
        JPanel swatchHolder = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        swatchHolder.add(paletteColoursPanel);

        JPanel coloursPanel = new JPanel(new BorderLayout(0, 10));
        JLabel paletteLabel = new JLabel("Colour Palette");
        coloursPanel.add(paletteLabel, BorderLayout.NORTH);
        coloursPanel.add(swatchHolder, BorderLayout.CENTER);
        coloursPanel.add(createPaletteButton, BorderLayout.SOUTH);

        sidebarPanel.add(layersPanel, BorderLayout.CENTER);
        sidebarPanel.add(coloursPanel, BorderLayout.SOUTH);
    }


    private void initializeActionListeners() {
        homeButton.addActionListener(this);
        undoButton.addActionListener(this);
        redoButton.addActionListener(this);
        importButton.addActionListener(this);
        searchButton.addActionListener(this);
        selectButton.addActionListener(this);
        drawButton.addActionListener(this);
        shapeButton.addActionListener(this);
        widthButton.addActionListener(this);
        exportButton.addActionListener(this);
        saveButton.addActionListener(this);
        publishButton.addActionListener(this);
        createPaletteButton.addActionListener(this);
        toggleVisibilityButton.addActionListener(this);
        deleteLayerButton.addActionListener(this);

        for (ColourSwatchButton colourButton : paletteButtons) {
            colourButton.addActionListener(this);
        }
    }


    @Override
    public void actionPerformed(ActionEvent e) {
        Object source = e.getSource();
        if (source == homeButton) {
            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to exit the canvas?",
                    "Exit Canvas",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE
            );

            if (choice == JOptionPane.YES_OPTION && viewManagerModel != null) {
                viewManagerModel.setState(HomeViewModel.VIEW_NAME);
                viewManagerModel.notifyViewChanged();
            }
            // Exit canvas, return to Home view
            homeAction.run();
        } else if (source == undoButton) {
            // Undo the last edit (only if Undo/Redo is wired up)
            if (undoRedoController != null) {
                undoRedoController.undo();
            }

        } else if (source == redoButton) {
            // Redo the last undone edit (only if Undo/Redo is wired up)
            if (undoRedoController != null) {
                undoRedoController.redo();
            }

        } else if (source == importButton) {
            // Import image
            JFileChooser fileChooser = new JFileChooser();
            int result = fileChooser.showOpenDialog(this);
            if (result == JFileChooser.APPROVE_OPTION) {
                File selectedFile = fileChooser.getSelectedFile();
                final CanvasState currentState = canvasViewModel.getState();
                importImageController.execute(selectedFile, currentState.getProjectId());
            }

        } else if (source == searchButton) {
            SearchForImageDialogView dialog =
                    new SearchForImageDialogView(
                            SwingUtilities.getWindowAncestor(this),
                            searchViewModel,
                            canvasViewModel
                    );
            dialog.setImportController(importImageController);
            dialog.setSearchController(searchForImageController);

            dialog.setVisible(true);

        } else if (source == selectButton) {
            canvasPanel.setTool(DrawingPanel.Tool.SELECT);

        } else if (source == drawButton) {
            canvasPanel.setTool(DrawingPanel.Tool.DRAW);
            canvasPanel.startNewDrawing();

        } else if (source == shapeButton) {
            canvasPanel.setTool(DrawingPanel.Tool.SHAPE);
            shapeMenu.show(shapeButton, 0, shapeButton.getHeight());

        } else if (source == widthButton) {
            widthMenu.show(widthButton, 0, widthButton.getHeight());

        } else if (source == createPaletteButton) {
            if (paletteDialog != null && paletteDialog.isDisplayable()) {
                paletteDialog.toFront();
            } else {
                paletteDialog = new ColourPaletteDialogView(
                        SwingUtilities.getWindowAncestor(this), colourPaletteViewModel,
                        generatePaletteController,
                        savePaletteController, canvasPanel);
                paletteDialog.setVisible(true);
            }

        } else if (source instanceof ColourSwatchButton && paletteButtons.contains(source)) {
            selectPaletteColour((ColourSwatchButton) source);

        } else if (source == saveButton) {
            if (saveProjectController != null) {
                saveProjectController.execute(canvasViewModel.getState().getProjectId());
            }
        } else if (source == exportButton) {
            exportProject();

        } else if (source == toggleVisibilityButton) {
            final int index = layerList.getSelectedIndex();
            if (index >= 0 && manageLayersController != null) {
                manageLayersController.toggleVisibility(
                        canvasViewModel.getState().getProjectId(), index);
            }

        } else if (source == deleteLayerButton) {
            final int index = layerList.getSelectedIndex();
            if (index >= 0 && manageLayersController != null) {
                manageLayersController.deleteLayer(
                        canvasViewModel.getState().getProjectId(), index);
            }

        } else if (source == publishButton) {
            if (publishProjectController == null) {
                JOptionPane.showMessageDialog(
                        this,
                        "Cannot publish in this preview.",
                        "Error",
                        JOptionPane.INFORMATION_MESSAGE
                );
                return;
            }

            // Publish project
            Window parentWindow = SwingUtilities.getWindowAncestor(this);
            final CanvasState currentState = canvasViewModel.getState();

            PublishProjectDialogView dialog = new PublishProjectDialogView(
                    parentWindow,
                    currentState.getTitle(),
                    createCanvasPreview()
            );
            dialog.setVisible(true);

            if (dialog.isPublished() && publishProjectController != null) {
                publishProjectController.execute(
                        currentState.getProjectId(),
                        dialog.getPublishName(),
                        dialog.getPublishDescription()
                );
            }
        }
    }

    private void updatePublishMessage(CanvasState canvasState) {
        if (canvasState.getPublishMessage() != null
                && !canvasState.getPublishMessage().isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    canvasState.getPublishMessage(),
                    "Publish",
                    JOptionPane.INFORMATION_MESSAGE
            );
            canvasState.setPublishMessage("");
        }
    }

    private JComponent createCanvasPreview() {
        int width = canvasPanel.getWidth();
        int height = canvasPanel.getHeight();
        if (width <= 0 || height <= 0) {
            width = canvasPanel.getPreferredSize().width;
            height = canvasPanel.getPreferredSize().height;
        }

        // convert to image
        BufferedImage snapshot = new BufferedImage(width, height, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = snapshot.createGraphics();
        canvasPanel.paint(g2d);
        g2d.dispose();

        //resize
        double scale = Math.min(380.0 / width, 230.0 / height);
        int scaledWidth = Math.max(1, (int) Math.round(width * scale));
        int scaledHeight = Math.max(1, (int) Math.round(height * scale));
        java.awt.Image scaledImage = snapshot.getScaledInstance(
                scaledWidth, scaledHeight, java.awt.Image.SCALE_SMOOTH
        );

        return new JLabel(new ImageIcon(scaledImage));
    }

    public void setImportImageController(ImportImageController importImageController) {
        this.importImageController = importImageController;
    }

    public void setSearchForImageController(SearchForImageController searchForImageController) {
        this.searchForImageController = searchForImageController;
    }

    public void setPublishProjectController(PublishProjectController publishProjectController) {
        this.publishProjectController = publishProjectController;
    }

    public void setGeneratePaletteController(GeneratePaletteController generatePaletteController) {
        this.generatePaletteController = generatePaletteController;
    }

    public void setSavePaletteController(SavePaletteController savePaletteController) {
        this.savePaletteController = savePaletteController;
    }

    /**
     * Fills the sidebar swatches with the saved palette colours.
     */
    private void updatePaletteSwatches() {
        System.out.println("Saved palette colours: "
                + colourPaletteViewModel.getState().getSavedColours());
        final List<String> colours = colourPaletteViewModel.getState().getSavedColours();
        final String drawingColour = freeDrawViewModel.getState().getCurrentColour();
        for (int i = 0; i < paletteButtons.size(); i++) {
            final ColourSwatchButton button = paletteButtons.get(i);
            if (i < colours.size()) {
                button.setColour(Color.decode(colours.get(i)));
                button.putClientProperty("hex", colours.get(i));
                button.setToolTipText(colours.get(i));
                button.setEnabled(true);
                button.setChosen(colours.get(i).equalsIgnoreCase(drawingColour));
            } else {
                button.setColour(null);
                button.putClientProperty("hex", null);
                button.setToolTipText(null);
                button.setEnabled(false);
                button.setChosen(false);
            }
        }
    }

    /**
     * Makes a saved palette colour the drawing colour, and outlines its swatch.
     */
    private void selectPaletteColour(ColourSwatchButton button) {
        final String hex = (String) button.getClientProperty("hex");
        if (hex == null) {
            return;   // empty swatch
        }
        freeDrawViewModel.getState().setCurrentColour(hex);
        drawShapeViewModel.getState().setCurrentColour(hex);   // shapes use the same colour
        for (ColourSwatchButton other : paletteButtons) {
            other.setChosen(other == button);
        }
    }

    /**
     * Picks a shape from the Shape dropdown and switches to the Shape tool.
     */
    private void chooseShape(String shape) {
        drawShapeViewModel.getState().setSelectedShapeType(shape.toUpperCase());
        shapeButton.setText(shape + "▾"); //
        shapeButton.setSelected(true);
        canvasPanel.setTool(DrawingPanel.Tool.SHAPE);
    }

    /**
     * Picks a line width from the Width dropdown.
     */
    private void chooseWidth(int width) {
        freeDrawViewModel.getState().setCurrentWidth(width);
        drawShapeViewModel.getState().setCurrentWidth(String.valueOf(width));
        widthButton.setText(width + " px ▾"); //
    }

    /** Set the controller to execute the free draw use case. */
    public void setFreeDrawController(FreeDrawController freeDrawController) {
        canvasPanel.setFreeDrawController(freeDrawController);
    }

    /** Set the controller to execute the draw shape use case. */
    public void setDrawShapeController(DrawShapeController drawShapeController) {
        canvasPanel.setDrawShapeController(drawShapeController);
    }

    /** Set the controller to execute the move shape use case. */
    public void setMoveShapeController(MoveShapeController moveShapeController) {
        canvasPanel.setMoveShapeController(moveShapeController);
    }

    /** Set the controller to execute the move stroke use case. */
    public void setMoveStrokeController(MoveStrokeController moveStrokeController) {
        canvasPanel.setMoveStrokeController(moveStrokeController);
    }

    /** Set the controller to execute the save project use case. */
    public void setSaveProjectController(SaveProjectController controller) {
        saveProjectController = controller;
    }

    /** Set the controller to execute the undo/redo use case. */
    public void setUndoRedoController(UndoRedoController undoRedoController) {
        this.undoRedoController = undoRedoController;
    }

    /** Set the controller to execute manage layers use case. */
    public void setManageLayersController(ManageLayersController manageLayersController) {
        this.manageLayersController = manageLayersController;
        layerList.setTransferHandler(new LayerTransferHandler(
                layerList,
                () -> canvasViewModel.getState().getProjectId(),
                manageLayersController));
    }

    /** Set the controller to execute edit image use case. */
    public void setEditImageController(EditImageController editImageController) {
        canvasPanel.setEditImageController(editImageController);
    }

    /** Set the controller to execute export project use case. */
    public void setExportProjectController(ExportProjectController exportProjectController) {
        this.exportProjectController = exportProjectController;
    }

    private void exportProject() {
        if (exportProjectController == null) {
            return;
        }
        final CanvasState currentState = canvasViewModel.getState();
        final String title = currentState.getTitle();
        final String suggestedName = (title == null || title.isBlank()) ? "collage" : title;

        final JFileChooser chooser = new JFileChooser();
        chooser.setDialogTitle("Export Project as PNG");
        chooser.setFileFilter(new FileNameExtensionFilter("PNG image (*.png)", "png"));
        chooser.setSelectedFile(new File(suggestedName + ".png"));

        // Alternative flow 3a: the user cancels the download
        if (chooser.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }

        File file = chooser.getSelectedFile();
        if (!file.getName().toLowerCase().endsWith(".png")) {
            file = new File(file.getParentFile(), file.getName() + ".png");
        }
        if (file.exists()) {
            final int choice = JOptionPane.showConfirmDialog(this,
                    file.getName() + " already exists. Replace it?",
                    "Confirm export", JOptionPane.YES_NO_OPTION);
            if (choice != JOptionPane.YES_OPTION) {
                return;
            }
        }
        exportProjectController.execute(currentState.getProjectId(), file);
    }

    private void updateExportMessage(CanvasState canvasState) {
        final String message = canvasState.getExportMessage();
        if (message != null && !message.isEmpty()) {
            canvasState.setExportMessage("");
            JOptionPane.showMessageDialog(this, message, "Export Project",
                    JOptionPane.INFORMATION_MESSAGE);
        }
    }

    @Override
    public void stateChanged() {
        CanvasState canvasState = canvasViewModel.getState();
        undoButton.setEnabled(
                undoRedoController != null && canvasState.getCanUndo());
        redoButton.setEnabled(
                undoRedoController != null && canvasState.getCanRedo());
        updateErrorMessage(canvasState);
        updateExportMessage(canvasState);
        updatePublishMessage(canvasState);
        String message = canvasState.getSaveMessage();
        if (message != null && !message.isBlank()) {
            canvasState.setSaveMessage("");
            JOptionPane.showMessageDialog(this, message);
        }
        titleLabel.setText(canvasState.getTitle());
        canvasPanel.setBackground(canvasState.getCanvasColour());
        canvasPanel.updateCanvasSize();
        canvasPanel.revalidate();
        canvasPanel.repaint();
        updateLayerPanel(canvasState);
    }

    private void updateLayerPanel(CanvasState canvasState) {
        updateLayerList(canvasState.getLayerNames());
        layerList.setSelectedValue(canvasState.getSelectedLayerName(), true);
    }

    private void updateLayerList(List<String> layerNames) {
        layerModel.clear();
        for (String name : layerNames) {
            layerModel.addElement(name);
        }
    }

    private void updateErrorMessage(CanvasState canvasState) {
        if (canvasState.getErrorMessage() != null
                && !canvasState.getErrorMessage().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    canvasState.getErrorMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
            canvasState.setErrorMessage("");
        }
    }
}