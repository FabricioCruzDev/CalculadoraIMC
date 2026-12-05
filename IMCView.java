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
      
        stage.setTitle("Calculadora IMC");
        
        Label lblPeso = new Label("Peso: ");
        TextField fieldPeso = new TextField();
        fieldPeso.setPromptText("Digite o seu peso");
        
        Label lblAltura = new Label("Digite a altura: ");
        TextField fieldAltura = new TextField();
        fieldAltura.setPromptText("Digite a sua altura");

        Label lblResultado = new Label("Resultado: ");
 
        Button btnCalcular = new Button("Calcular");
        btnCalcular.setOnAction(event -> {
            double peso = Double.parseDouble(fieldPeso
                .getText().trim());
            double altura = Double.parseDouble(fieldAltura
                .getText().trim());
            
            lblResultado.setText("Resultado" + gerarResultado(peso, altura));
        });
        
        GridPane gridPane = new GridPane();
        gridPane.setHgap(10);
        gridPane.setVgap(10);
        gridPane.setPadding(new Insets(5));

        gridPane.addRow(0, lblPeso, fieldPeso);
        gridPane.addRow(1, lblAltura, fieldAltura);

        VBox layout = new VBox(gridPane, btnCalcular, lblResultado);

        Scene scene = new Scene(layout, 500, 600);

        stage.setScene(scene);
        stage.show();
    }

    private String gerarResultado(double peso, double altura){
        IMC imc = new IMC(peso, altura);
        double resultado = imc.calcularIMC();

        return String.format("%.2f", resultado);
    }

    public static void main(String[] args) {
        launch(args);
    }
}




