module bd.edu.seu.journeythroughfx {
    requires javafx.controls;
    requires javafx.fxml;


    opens bd.edu.seu.journeythroughfx to javafx.fxml;
    exports bd.edu.seu.journeythroughfx;
}