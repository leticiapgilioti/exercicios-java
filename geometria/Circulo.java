public class Circulo {
    private double raio;
    private double area;

    public Circulo(double raio) {
        this.raio = raio;
        this.area = 0;
    }

    public double getRaio() {
        return raio;
    }

    public void setRaio(double raio) {
        this.raio = raio;
    }

    public double getArea() {
        return area;
    }

    public void setArea(double area) {
        this.area = area;
    }

    public void calcularArea() {
        area = Math.PI * Math.pow(raio, 2);
    }
}

class ExercicioCirculo {
    public static void main(String[] args) {
        double[] areas = new double[10];

        for (int i = 0; i < 10; i++) {
            double raio = (i + 1) * 0.8;

            Circulo circulo = new Circulo(raio);
            circulo.calcularArea();

            areas[i] = circulo.getArea();

            System.out.println("Círculo " + (i + 1) + " -> raio: " + circulo.getRaio()
                    + ", área: " + circulo.getArea());
        }

        System.out.println("\nVetor de áreas:");
        for (double area : areas) {
            System.out.println(area);
        }
    }
} 
    

