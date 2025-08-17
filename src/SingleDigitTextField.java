import javafx.scene.control.TextField;
import javafx.scene.control.TextFormatter;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;

public class SingleDigitTextField extends TextField {

    private SingleDigitTextField previous;
    private SingleDigitTextField next;

    public SingleDigitTextField() {
        this.getStyleClass().add("single-digit-field");


        // Limit to one digit
        setTextFormatter(new TextFormatter<>(change -> {
            String newText = change.getControlNewText();
            if (newText.length() > 1 || !change.getText().matches("\\d*")) {
                return null;
            }
            return change;
        }));

        // Auto-move to next field on input
        textProperty().addListener((obs, oldText, newText) -> {
            if (!newText.isEmpty() && next != null) {
                next.requestFocus();
                next.selectAll();
            }
        });

        // Backspace behavior
        addEventFilter(KeyEvent.KEY_PRESSED, event -> {
            if (event.getCode() == KeyCode.BACK_SPACE  && previous != null) {
                clear();
                previous.requestFocus();
                previous.selectAll();
                event.consume();
            }
        });
    }

    public void setPrevious(SingleDigitTextField previous) {
        this.previous = previous;
    }

    public void setNext(SingleDigitTextField next) {
        this.next = next;
    }
}