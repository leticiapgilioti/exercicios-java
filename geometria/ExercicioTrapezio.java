class Trapezio {
    private double baseMaior;
    private double baseMenor;
    private double altura;
    private double area;

    public Trapezio(double baseMaior, double baseMenor, double altura) {
        this.baseMaior = baseMaior;
        this.baseMenor = baseMenor;
        this.altura = altura;
        this.area = 0;
    }

    public double getBaseMaior() {
        return baseMaior;
    }

    public void setBaseMaior(double baseMaior) {
        this.baseMaior = baseMaior;
    }

    public double getBaseMenor() {
        return baseMenor;
    }

    public void setBaseMenor(double baseMenor) {
        this.baseMenor = baseMenor;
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
        area = ((baseMaior + baseMenor) * altura) / 2;
    }
}

public class ExercicioTrapezio {
    public static void main(String[] args) {
        for (int i = 1; i <= 12; i++) {
            double baseMaior = i * 3.0;
            double baseMenor = i * 1.5;
            double altura = i * 2.0;

            Trapezio trapezio = new Trapezio(baseMaior, baseMenor, altura);
            trapezio.calcularArea();

            System.out.println("Trapézio " + i + " -> baseMaior: " + trapezio.getBaseMaior()
                    + ", baseMenor: " + trapezio.getBaseMenor()
                    + ", altura: " + trapezio.getAltura()
                    + ", área: " + trapezio.getArea());
        }
    }
}