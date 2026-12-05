/*
 * File: module-info.java
 * Author: Ficsor Anett
 * Copyright: 2026, Ficsor Anett
 * Group: szoftE2
 * Date: 2026-12-05
 * Github: https://github.com/anettficsor/gula
 * Licenc: MIT
 */

module com.example {
    requires javafx.controls;
    requires javafx.fxml;
    requires transitive javafx.graphics;

    opens com.example to javafx.fxml;
    exports com.example;
}
