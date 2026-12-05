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

    public String calcularIMC() {
        
        String classificacao;

        if (altura <= 0 || peso <= 0) return "Peso e Altura precisam\nser maiores do que zero";

        else {                        
            double imc = this.peso / (this.altura * this.altura);

            if (imc < 17) classificacao = "Muito abaixo do peso";

            else if (imc >= 17 && imc < 18.5) classificacao = "Abaixo do peso"; 

            else if (imc >= 18.5 && imc < 25) classificacao = "Peso normal";

            else if (imc >= 25 && imc < 30) classificacao = "Acima do peso";

            else if (imc >= 30 && imc < 35) classificacao = "Obesidade I";

            else if (imc >= 35 && imc < 40) classificacao = "Obesidade II (severa)";

            else classificacao = "Obesidade III (mórbida)";


            return String.format("%.2f", imc) + " " + classificacao;
        }
    }   
}

public class CalculadoraIMC{
    public static void main(String[] args) {
        IMC imc = new IMC(95.0, 0);
        
        String resultado = imc.calcularIMC();

        System.out.println(resultado);       
    }
}