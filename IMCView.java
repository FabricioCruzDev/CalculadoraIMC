import java.io.File;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.geometry.Insets;
import javafx.stage.Stage;


public class IMCView extends Application {
    
    @Override
    public void start(Stage stage) {
        
        // Declaração dos elementos
        stage.setTitle("Calculadora IMC");

        Label lblTitle = new Label("Calculadora IMC");
        lblTitle.getStyleClass().add("title");
               
        Label lblPeso = new Label("Peso: ");
        TextField fieldPeso = new TextField();
        fieldPeso.setPromptText("Digite... ex 85");
        
        Label lblAltura = new Label("Altura: ");
        TextField fieldAltura = new TextField();
        fieldAltura.setPromptText("Digite... ex 1.28");

        Label lblResultado = new Label();
        lblResultado.getStyleClass().add("result");
 
        Button btnCalcular = new Button("Calcular");

          
        // Chamada do método gerar resultado
        btnCalcular.setOnAction(event -> {
            try {
                double peso = Double.parseDouble(fieldPeso.getText().trim());
                double altura = Double.parseDouble(fieldAltura.getText().trim());
                lblResultado.setText(gerarResultado(peso, altura));
            } catch (Exception e) {
                lblResultado.setText("Os valores informados não são válidos");
            }
        });

        // Montagem do layout
        GridPane gridPane = new GridPane();
        gridPane.setHgap(10);
        gridPane.setVgap(10);
        gridPane.setPadding(new Insets(5));

        gridPane.addRow(0, lblPeso, fieldPeso);
        gridPane.addRow(1, lblAltura, fieldAltura);

        VBox layout = new VBox(lblTitle, gridPane, btnCalcular, lblResultado);

        Scene scene = new Scene(layout, 380, 400);
        scene.getStylesheets().add("file:///home/fabricio/dev/java_udemy/projetos/CalculadoraIMC/style.css");

        stage.setScene(scene);
        stage.show();
    }

    // Cria uma instância da classe IMC para requisitar o resultado
    private String gerarResultado(double peso, double altura){

        IMC imc = new IMC(peso, altura);

        String resultado = imc.calcularIMC();

        return resultado;
    }

    public static void main(String[] args) {
        launch(args);
    }
}