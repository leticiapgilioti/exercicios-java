class Retangulo {
    private double largura;
    private double altura;
    private double area;

    public Retangulo(double largura, double altura) {
        this.largura = largura;
        this.altura = altura;
        this.area = 0;
    }

    public double getLargura() {
        return largura;
    }

    public void setLargura(double largura) {
        this.largura = largura;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public double getArea() {
        return area;
    }

    public void setArea(double area) {
        this.area = area;
    }

    public void calcularArea() {
        area = largura * altura;
    }
}

public class ExercicioRetangulo {
    public static void main(String[] args) {
        for (int i = 1; i <= 15; i++) {
            double largura = i * 1.5;
            double altura = i * 2.0;

            Retangulo retangulo = new Retangulo(largura, altura);
            retangulo.calcularArea();

            System.out.println("Retângulo " + i + " -> largura: " + retangulo.getLargura()
                    + ", altura: " + retangulo.getAltura()
                    + ", área: " + retangulo.getArea());
        }
    }
}