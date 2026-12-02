public class FractionDriver {

    public static void main(String [] args) {

    Fraction def = new Fraction();
    Fraction half = new Fraction(1, 2);
    Fraction str = new Fraction("7/8");
    Fraction f = new Fraction(13,91);
    f.reduce();
    System.out.println(f);
    

     Fraction sum = new Fraction(0, 1);
Fraction oneSeventh = new Fraction(1, 7); {
        for (int i = 0; i < 7; i++) {
            sum = Fraction.add(sum, oneSeventh);
        }
        System.out.println("7 x 1/7 =" + sum); 
    }
}



}
