import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Rectangle2D;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.chart.PieChart;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Line;
import javafx.stage.Screen;
import javafx.stage.Stage;

import java.time.LocalDate;


public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {
        Parent root = createMainLayout();
        Rectangle2D screenBounds = Screen.getPrimary().getVisualBounds();
        double sceneHeight = screenBounds.getHeight() * 0.8;
        double sceneWidth = sceneHeight * 0.7;

        Scene scene = new Scene(root, sceneWidth, sceneHeight);

        //apply CSS
        scene.getStylesheets().add(getClass().getResource("myStyle.css").toExternalForm());

        //Initialise stage
        primaryStage.setTitle("ChronoMetrics Light");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    private Parent createMainLayout() {
        //Dividing scene into preferred layout
        HBox hBox = new HBox();
        VBox statsColumn = createStatsColumn();
        VBox inputColumn = createInputColumn();
        Line separator = new Line();
        separator.setStrokeWidth(1);
        separator.setStroke(Paint.valueOf("WHITE"));
        hBox.getChildren().addAll(inputColumn, separator, statsColumn);
        VBox root = new VBox(hBox);
        separator.setStartY(0);
        separator.setEndY(1000);
        separator.setTranslateY(30);

        //scaling VBoxes
        statsColumn.prefWidthProperty().bind(root.widthProperty().multiply(0.6));
        inputColumn.prefWidthProperty().bind(root.widthProperty().multiply(0.4));

        return root;
    }

    private VBox createStatsColumn() {
        VBox vBox = new VBox();
        vBox.getStyleClass().add("columnRight");

        //create elements
        Label statLabel = new Label("Stats");
        statLabel.getStyleClass().add("title-label");


        //TODO: Make PieChart interactive with JSON
        //Mock data
        ObservableList<PieChart.Data> timeBreakdownData =
                FXCollections.observableArrayList(
                        new PieChart.Data("Work", 45),
                        new PieChart.Data("Recreation", 30),
                        new PieChart.Data("Other", 15),
                        new PieChart.Data("Untracked", 10));

        //Hover pie chart label
        final Label caption = new Label("");
        caption.setTextFill(Color.BLACK);
        caption.setStyle("-fx-font: 12 arial;");

        PieChart timeBreakdown = new PieChart(timeBreakdownData);
        // Create overlay layout
        StackPane pieContainer = new StackPane();
        pieContainer.getChildren().addAll(timeBreakdown, caption);

        // Make sure caption starts invisible
        caption.setVisible(false);

        // Show label when clicked
        for (PieChart.Data data : timeBreakdown.getData()) {
            data.getNode().addEventHandler(MouseEvent.MOUSE_ENTERED, mouseEvent -> {
                caption.setText((int) data.getPieValue() + "%");
                caption.setTranslateX(mouseEvent.getX());
                caption.setTranslateY(mouseEvent.getY());
                caption.setVisible(true);
            });
            data.getNode().addEventHandler(MouseEvent.MOUSE_EXITED,
                    _ -> caption.setVisible(false));
        }
        //scrollable list of events during the day
        VBox eventList = new VBox();


        // Populate vbox
        vBox.getChildren().addAll(statLabel, pieContainer);

        //TODO: Scrollable overview of events
        return vBox;
    }

    private VBox createInputColumn() {
        VBox vBox = new VBox();
        vBox.getStyleClass().add("columnLeft");
        //create elements and populate column (vbox) with elements
        //TODO: possibly move this to a separate class
        Label createDayEntryLabel = new Label("Choose date");
        createDayEntryLabel.getStyleClass().add("title-label");
        DatePicker datePicker = new DatePicker(LocalDate.now());
        enableArrowKeyNavigation(datePicker);
        //TODO: Button functionality

        //wakeuptime and sleeptime
        TimeInputConstruct wakeUpTimeConstruct = new TimeInputConstruct("Wake-up time");
        TimeInputConstruct bedTimeConstruct = new TimeInputConstruct("Bed time");
        Button updateDayButton = new Button("Update sleep data");

        //test timeparsing
        updateDayButton.setOnAction(event -> {

        });
        //Description input field
        HBox descriptionConstruct = new HBox();
        descriptionConstruct.setStyle("-fx-spacing: 10px;");
        Label descriptionLabel = new Label("Description");
        TextField descriptionField = new TextField();
        descriptionConstruct.getChildren().addAll(descriptionLabel, descriptionField);

        //Time input fields
        Label logEventLabel = new Label("Log event");
        logEventLabel.getStyleClass().add("title-label");
        TimeInputConstruct startTimeInput = new TimeInputConstruct("Start time");
        TimeInputConstruct endTimeInput = new TimeInputConstruct("End time");


        //Dropdown menu to select the type
        ComboBox<String> activityTypeSelector = new ComboBox<>();
        activityTypeSelector.getItems().addAll("Recreation", "Work", "Other");

        //TODO: Button that parses info on click or enter
        Button createActivityButton = new Button("Create event");

        //spacer to push the instructions all the way to the bottom of the column
        Region spacer = new Region();
        VBox.setVgrow(spacer, Priority.ALWAYS);

        //Label with instructions
        HBox instructionWrapper = new HBox();
        instructionWrapper.setStyle("-fx-alignment: bottom-left");
        Label instructions = new Label("instructions");
        instructionWrapper.getChildren().addAll(instructions);

        vBox.getChildren().addAll(
                createDayEntryLabel,
                datePicker,
                wakeUpTimeConstruct,
                bedTimeConstruct,
                updateDayButton,
                logEventLabel,
                descriptionConstruct,
                startTimeInput,
                endTimeInput,
                activityTypeSelector,
                createActivityButton
                //TODO: make the keybind instructions per field
//                spacer,
//                instructionWrapper
        );

        return vBox;
    }

    public static void enableArrowKeyNavigation(DatePicker datePicker) {
        datePicker.getEditor().setOnKeyPressed(event -> {
            LocalDate current = datePicker.getValue();
            if (current == null) {
                current = LocalDate.now();
            }

            switch (event.getCode()) {
                case RIGHT -> datePicker.setValue(current.plusDays(1));
                case LEFT -> datePicker.setValue(current.minusDays(1));
                case UP -> datePicker.setValue(current.plusMonths(1));
                case DOWN -> datePicker.setValue(current.minusMonths(1));
                default -> {
                    return; // Ignore other keys
                }
            }

            // Update the editor text to match the new date
            datePicker.getEditor().setText(datePicker.getConverter().toString(datePicker.getValue()));

            event.consume();
        });
    }

    public static void main(String[] args) {
        launch(args);
    }
}