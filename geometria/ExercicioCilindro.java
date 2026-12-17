class Cilindro {
    private double raio;
    private double altura;
    private double volume;

    public Cilindro(double raio, double altura) {
        this.raio = raio;
        this.altura = altura;
        this.volume = 0;
    }

    public double getRaio() {
        return raio;
    }

    public void setRaio(double raio) {
        this.raio = raio;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public double getVolume() {
        return volume;
    }

    public void setVolume(double volume) {
        this.volume = volume;
    }

    public void calcularVolume() {
        volume = Math.PI * Math.pow(raio, 2) * altura;
    }
}

public class ExercicioCilindro {
    public static void main(String[] args) {
        for (int i = 1; i <= 25; i++) {
            double raio = i * 0.5;
            double altura = i * 1.2;

            Cilindro cilindro = new Cilindro(raio, altura);
            cilindro.calcularVolume();

            System.out.println("Cilindro " + i + " -> raio: " + cilindro.getRaio()
                    + ", altura: " + cilindro.getAltura()
                    + ", volume: " + cilindro.getVolume());
        }
    }
}