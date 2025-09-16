public class PintarPiramide {
    public static final double CAPACIDADE_LATA = 18;
    public static final double RENDIMENTO = 4.76;
    public static final double TIPO1 = 127.90;
    public static final double TIPO2 = 258.98;
    public static final double TIPO3 = 344.34;

    private double ab;
    private double h;
    private int tipoTinta;

    public PintarPiramide(double ab, double h, int tipoTinta) {
        setAb(ab);
        setH(h);
        setTipoTinta(tipoTinta);
    }

    public void setAb(double ab) {
        this.ab = ab > 0 ? ab : 1;
    }

    public void setH(double h) {
        this.h = h > 0 ? h : 1;
    }

    public void setTipoTinta(int tipoTinta) {
        this.tipoTinta = (tipoTinta >= 1 && tipoTinta <= 3) ? tipoTinta : 1;
    }

    public double getA1() {
        return Math.sqrt(Math.pow(h, 2) + Math.pow(ab / 2, 2));
    }

    public double getAreaTriangulo() {
        return (ab * getA1()) / 2;
    }

    public double getAreaBase() {
        return ab * ab;
    }

    public double getAreaTotal() {
        return 4 * getAreaTriangulo() + getAreaBase();
    }

    public double getLitros() {
        return getAreaTotal() / RENDIMENTO;
    }

    public double getLatas() {
        return Math.ceil(getLitros() / CAPACIDADE_LATA);
    }

    public double getPrecoLata() {
        if (tipoTinta == 1) return TIPO1;
        if (tipoTinta == 2) return TIPO2;
        return TIPO3;
    }

    public double getPrecoTotal() {
        return getLatas() * getPrecoLata();
    }

    public double getVolume() {
        return (getAreaBase() * h) / 3;
    }

    public String toString() {
        return "ab: " + ab +
                "\nh: " + h +
                "\na1: " + getA1() +
                "\nArea Triangulo: " + getAreaTriangulo() +
                "\nArea Base: " + getAreaBase() +
                "\nArea Total: " + getAreaTotal() +
                "\nTipo de Tinta: " + tipoTinta +
                "\nLitros: " + getLitros() +
                "\nLatas: " + getLatas() +
                "\nPreco: " + getPrecoTotal() +
                "\nVolume: " + getVolume();
    }
}
