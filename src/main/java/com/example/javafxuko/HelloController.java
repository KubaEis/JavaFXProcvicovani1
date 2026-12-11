package com.example.javafxuko;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.paint.Color;

import java.io.IOException;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class HelloController {
    @FXML
    private TextField nazevKnihy, autor, rokVydani;
    @FXML
    private TextArea poznamka;
    @FXML
    private Button ulozit, vymazat, konec;
    @FXML
    private MenuItem ulozitMenu, vymazatMenu, konecMenu;
    @FXML
    private Label stavLabel, pocetLabel;

    private final Path soubor = Path.of("knihy.txt");
    private int pocetUlozenych = 0;

    @FXML
    public void initialize() {
        stavLabel.setText("");
        aktualizujPocet();
    }

    @FXML
    public void onUlozitButtonPressed() {
        String nazev = nazevKnihy.getText().trim();
        String jmenoAutora = autor.getText().trim();
        String rok = rokVydani.getText().trim();

        // kontrola vstupu
        if (nazev.isEmpty() || jmenoAutora.isEmpty()) {
            zobrazChybu("Vyplňte název knihy i autora.");
            return;
        }
        try {
            Integer.parseInt(rok);
        } catch (NumberFormatException e) {
            zobrazChybu("Rok vydání musí být celé číslo.");
            return;
        }

        // pridani na konec souboru (soubor se vytvori, pokud neexistuje)
        try (Writer w = Files.newBufferedWriter(soubor, StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {
            w.write("Název: " + nazev + "\n");
            w.write("Autor: " + jmenoAutora + "\n");
            w.write("Rok vydání: " + rok + "\n");
            w.write("Poznámka: " + poznamka.getText().trim() + "\n");
            w.write("----------------------------\n");
        } catch (IOException e) {
            zobrazChybu("Knihu se nepodařilo uložit: " + e.getMessage());
            return;
        }

        pocetUlozenych++;
        aktualizujPocet();
        vymazPole();
        stavLabel.setTextFill(Color.GREEN);
        stavLabel.setText("Kniha byla uložena.");
    }

    @FXML
    public void onVymazatButtonPressed() {
        vymazPole();
        stavLabel.setText("");
    }

    @FXML
    public void onKonecButtonPressed() {
        Platform.exit();
    }

    @FXML
    public void onOAplikaciPressed() {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("O aplikaci");
        alert.setHeaderText("Evidence knih");
        alert.setContentText("Autor: Jakub a Dan");
        alert.showAndWait();
    }

    private void vymazPole() {
        nazevKnihy.clear();
        autor.clear();
        rokVydani.clear();
        poznamka.clear();
    }

    private void aktualizujPocet() {
        pocetLabel.setText("Uloženo knih: " + pocetUlozenych);
    }

    private void zobrazChybu(String zprava) {
        stavLabel.setTextFill(Color.RED);
        stavLabel.setText("Kniha nebyla uložena.");
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Chyba");
        alert.setHeaderText("Chybné údaje");
        alert.setContentText(zprava);
        alert.showAndWait();
    }
}
