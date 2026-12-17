class Losango {
    private double diagonalMaior;
    private double diagonalMenor;
    private double area;

    public Losango(double diagonalMaior, double diagonalMenor) {
        this.diagonalMaior = diagonalMaior;
        this.diagonalMenor = diagonalMenor;
        this.area = 0;
    }

    public double getDiagonalMaior() {
        return diagonalMaior;
    }

    public void setDiagonalMaior(double diagonalMaior) {
        this.diagonalMaior = diagonalMaior;
    }

    public double getDiagonalMenor() {
        return diagonalMenor;
    }

    public void setDiagonalMenor(double diagonalMenor) {
        this.diagonalMenor = diagonalMenor;
    }

    public double getArea() {
        return area;
    }

    public void setArea(double area) {
        this.area = area;
    }

    public void calcularArea() {
        area = (diagonalMaior * diagonalMenor) / 2;
    }
}

public class ExercicioLosango {
    public static void main(String[] args) {
        for (int i = 1; i <= 18; i++) {
            double diagonalMaior = i * 2.0;
            double diagonalMenor = i * 1.0;

            Losango losango = new Losango(diagonalMaior, diagonalMenor);
            losango.calcularArea();

            System.out.println("Losango " + i + " -> diagonalMaior: " + losango.getDiagonalMaior()
                    + ", diagonalMenor: " + losango.getDiagonalMenor()
                    + ", área: " + losango.getArea());
        }
    }
}