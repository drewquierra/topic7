module com.ceems.studentmanagementsystem {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens com.ceems.studentmanagementsystem to javafx.fxml;
    exports com.ceems.studentmanagementsystem;
}

