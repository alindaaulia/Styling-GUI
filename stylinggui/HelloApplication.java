package com.example.stylinggui;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import javafx.geometry.Insets;

import java.io.FileWriter;
import java.io.IOException;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage){

        // Komponen label
        Label lblNama = new Label("Nama lengkap");
        TextField tfNama = new TextField();

        Label lblNIM = new Label("NIM");
        TextField tfNIM = new TextField();

        Label lblKelas = new Label("Kelas");
        TextField tfKelas = new TextField();

        Label lblJurusan = new Label("Jurusan");
        TextField tfJurusan = new TextField();

        // Tombol Button
        Button btnSimpan = new Button("Simpan");


        // Layout GridPane
        GridPane grid = new GridPane();
        grid.setHgap(10);
        grid.setVgap(10);
        grid.setPadding(new Insets(20));

        grid.add(lblNama, 0, 0);
        grid.add(tfNama, 1, 0);

        grid.add(lblNIM, 0, 1);
        grid.add(tfNIM, 1, 1);

        grid.add(lblKelas, 0, 2);
        grid.add(tfKelas, 1, 2);

        grid.add(lblJurusan, 0, 3);
        grid.add(tfJurusan, 1, 3);

        grid.add(btnSimpan, 1, 4);


        // Event Handling
        btnSimpan.setOnAction (e -> {
            String nama = tfNama.getText();
            String nim = tfNIM.getText();
            String kelas = tfKelas.getText();
            String jurusan = tfJurusan.getText();

            //Validasi tidak boleh kosong
            if (nama.isEmpty() || nim.isEmpty() || kelas.isEmpty() || jurusan.isEmpty()) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("Semua data wajib diisi !!!");
                alert.show();
                return;
            }

            //Validasi NIM harus angka
            if (!nim.matches("\\d+")){
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setContentText("NIM hanya boleh berupa angka!!!");
                alert.show();
                return;
            }

            // Simpan file di .txt
            try{
                FileWriter writer = new FileWriter("data_nama.txt", true);

                writer.write("Nama : "+ nama + "\n");
                writer.write("NIM : " + nim + "\n");
                writer.write("Kelas : " + kelas + "\n");
                writer.write("Jurusan : " + jurusan + "\n");

                writer.close();

                Alert alert = new Alert(Alert.AlertType.INFORMATION);
                alert.setContentText("Data Berhasil disimpan");
                alert.show();

            }catch (IOException ex) {
                ex.printStackTrace();
            }

            tfNama.clear();
            tfNIM.clear();
            tfKelas.clear();
            tfJurusan.clear();
        });

        // Scene & Stage
        Scene scene = new Scene(grid, 400, 300);
        scene.getStylesheets().add(
          getClass().getResource("/style.css").toExternalForm()
        );
        stage.setTitle("Form Data Mahasiswa");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args){
        launch(args);
    }
}
