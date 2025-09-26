module co.edu.uniquindio.poo.proyectofinal2 {
    requires javafx.controls;
    requires javafx.fxml;


    opens co.edu.uniquindio.poo.proyectofinal2 to javafx.fxml;
    exports co.edu.uniquindio.poo.proyectofinal2;
}