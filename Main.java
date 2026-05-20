public class Main {
    public static void main(String[] args) {
        Retangulo ret = new Retangulo();

        System.out.println("Padrão - Área: " + ret.calcularArea() + " | Perímetro: " + ret.calcularPerimetro());

        ret.setAltura(5.5);
        ret.setLargura(10.0);
        System.out.println("Modificado - Área: " + ret.calcularArea() + " | Perímetro: " + ret.calcularPerimetro());

        ret.setAltura(25.0); 
        System.out.println("Após tentativa inválida - Altura: " + ret.getAltura());
    }
}