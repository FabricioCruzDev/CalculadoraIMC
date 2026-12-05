
class IMC {
    private double peso;
    private double altura;

    public IMC(double peso, double altura) {
        this.peso = peso;
        this.altura = altura;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public double getPeso() {
        return this.peso;
    } 

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public double getAltura() {
        return this.altura;
    }

    public double calcularIMC(double peso, double altura) {
        return peso/ (altura * altura);
    }   
}

public class CalculadoraIMC{
    public static void main(String[] args) {
        IMC imc = new IMC(95.0, 1.80);
        
        double resultado = imc.calcularIMC(imc.getPeso(), imc.getAltura());

        System.out.println("O IMC é igual a: " + resultado);
        
    }
}