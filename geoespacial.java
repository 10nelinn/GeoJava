public class geoespacial {

    public static double volumeCubo(double lado) {
        return Math.pow(lado, 3);
    }

    public static double areaCubo(double lado) {
        return 6 * lado * lado;
    }

    public static double volumeEsfera(double raio) {
        return (4.0 / 3.0) * Math.PI * Math.pow(raio, 3);
    }

    public static double areaEsfera(double raio) {
        return 4 * Math.PI * raio * raio;
    }

    public static double volumeCilindro(double raio, double altura) {
        return Math.PI * raio * raio * altura;
    }

    public static double areaCilindro(double raio, double altura) {
        return 2 * Math.PI * raio * (raio + altura);
    }

    public static double volumePrismaRetangular(double base, double altura, double comprimento) {
        return base * altura * comprimento;
    }

    public static double areaPrismaRetangular(double base, double altura, double comprimento) {
        return 2 * (base * altura + base * comprimento + altura * comprimento);
    }
}