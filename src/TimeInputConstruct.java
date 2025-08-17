import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;

import java.time.LocalTime;

class TimeInputConstruct extends HBox {
    private final Label label;
    private final SingleDigitTextField[] singleDigitTextFields = new SingleDigitTextField[4];

    LocalTime getTime() {
        String hourStr =
                (singleDigitTextFields[0].getText().isEmpty() ? "0" : singleDigitTextFields[0].getText()) +
                (singleDigitTextFields[1].getText().isEmpty() ? "0" : singleDigitTextFields[1].getText());

        String minuteStr =
                (singleDigitTextFields[2].getText().isEmpty() ? "0" : singleDigitTextFields[2].getText()) +
                (singleDigitTextFields[3].getText().isEmpty() ? "0" : singleDigitTextFields[3].getText());

        int hour = Integer.parseInt(hourStr);
        int minutes = Integer.parseInt(minuteStr);

        return LocalTime.of(hour, minutes);
    }


    TimeInputConstruct(String labelText) {
        this.label = new Label(labelText);
        Label colonLabel = new Label(":");

        this.getChildren().add(label);
        // Create 4 TimeInputFields and add them with spacing
        for (int i = 0; i < 4; i++) {
            if(i == 2){
                this.getChildren().add(colonLabel);
            }
            SingleDigitTextField field = new SingleDigitTextField();
            singleDigitTextFields[i] = field;
            this.getChildren().add(field);
        }

        //navigation between fields
        for (int i = 0; i < singleDigitTextFields.length; i++) {
            if (i > 0) {
                singleDigitTextFields[i].setPrevious(singleDigitTextFields[i - 1]);
            }
            if (i < singleDigitTextFields.length - 1) {
                singleDigitTextFields[i].setNext(singleDigitTextFields[i + 1]);
            }
        }



        // Add label and fields to the HBox
        this.getStyleClass().add("timeInputConstruct");
        this.setAlignment(Pos.BASELINE_LEFT);
    }
}