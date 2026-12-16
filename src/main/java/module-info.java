module telefone.agenda {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.ikonli.javafx;
    requires com.google.gson;

    opens telefone.agenda to javafx.fxml;
    exports telefone.agenda;
}