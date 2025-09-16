public class PintarCone {

    private static final double pi = 3.14;
    private static final double rendiment_tinta = 3.45;
    private static final double litro_tinta = 18;
    private static final double tipo1 = 238.90;
    private static final double tipo2 = 467.98;
    private static final double tipo3 = 758.34;

    private double raio;
    private double altura;
    private int tipotinta;


    public PintarCone() {
    }

    public PintarCone(double raio, double altura) {
        this.raio = raio;
        this.altura = altura;
        this.tipotinta = 1;
    }

    public PintarCone(double raio, double altura, int tipotinta) {
        this.raio = raio;
        this.altura = altura;
        this.tipotinta = tipotinta;
    }

    public double getGeratriz() {
        return Math.sqrt(Math.pow(this.raio, 2) + Math.pow(this.altura, 2));
    }

    public double getAreaFundo() {
        return pi * Math.pow(this.raio, 2);
    }

    public double getAreaLado() {
        return pi * this.raio * getGeratriz();
    }

    public double getAreaTotal() {
        return getAreaFundo() + getAreaLado();
    }

    public double getLitro() {
        return getAreaTotal() / rendiment_tinta;
    }

    public int getLatas() {
        return (int) (getLitro() / 18 + 1);
    }

    public double getTipotinta() {
        switch (tipotinta) {
            case 1:
                tipotinta = 1;
                return tipo1;
            case 2:
                tipotinta = 2;
                return tipo2;
            case 3:
                tipotinta = 3;
                return tipo3;

        }
        return 0;
    }
    @Override
    public String toString() {
        return "PintarCone{" +
                "raio=" + raio +
                ", altura=" + altura +
                ", tipotinta=" + tipotinta +
                ", precoTinta=" + getTipotinta() +
                ", area=" + getAreaTotal() +
                ", litros=" + getLitro() +
                ", latas=" + getLatas() +
                '}';
    }
}
