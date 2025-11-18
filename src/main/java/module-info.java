module br.unipar.demo {
    requires javafx.controls;
    requires javafx.fxml;


    opens br.unipar.demo to javafx.fxml;
    exports br.unipar.demo;
}