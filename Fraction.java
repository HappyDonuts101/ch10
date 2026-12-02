public class Fraction {

    //instance variables

    private int numerator;
    private int denominator;

    public Fraction() {

        numerator = 1; 
        denominator = 1;

    }
    
    public Fraction(int num, int denom) {
        numerator = num;
    

        if(denom!=0) {
            denominator = denom;
        } else {
            denominator = 1;
        }

    }

    public Fraction(String str) {
        int slash = str.indexOf("/");

        numerator = Integer.parseInt(str.substring(0,slash));
        denominator = Integer.parseInt((str.substring(slash+1)));


    }

    public Fraction(Fraction copy) {

        numerator = copy.numerator;
        denominator = copy.denominator;

    }
   
    public int getNum() {

        return numerator;

    }

    public int getDenom() {


        return denominator;
    }

    public String toString() {

        return numerator + "/" + denominator;
    }

    public double toDouble() {



        return (double) numerator / denominator;

    }

    public void setNum(int n) {
        numerator = n;


    }

    public void reduce() {
        int gcf =  GCF(numerator, denominator);

        numerator = numerator / gcf;
        denominator = denominator / gcf;

    }

    public void setDenom(int d) {
        if(d!=0) {

            denominator = d;
        }

    }

    public static Fraction multiply(Fraction a, Fraction b) {

        int num = a.numerator * b.numerator;
        int denom = a.denominator * b.denominator;

        Fraction result = new Fraction(num, denom);
         result.reduce();
         return  result;


    }

    public static Fraction divide (Fraction a, Fraction b) {

        // 6/7 / 6/7 = 6/7 * 7/6

        int top = a.numerator * b.denominator;
        int bottom = a.denominator * b.numerator;
        Fraction result = new Fraction(top,bottom);
       
        result.reduce();
        return result;

    }

    public static Fraction add(Fraction a, Fraction b) {

        int top = a.numerator * b.denominator + b.numerator * a.denominator;
        int bottom = a.denominator * b.denominator;
        Fraction result = new Fraction(top, bottom);
         result.reduce();
         return result;


    }

    public static Fraction subtract(Fraction a, Fraction b) {

        int top = a.numerator * b.denominator - b.numerator * a.denominator;
        int bottom = a.denominator * b.denominator;
        Fraction result = new Fraction(top, bottom);
       result.reduce();
       return result;

    }

     private int GCF(int a, int b) {
        int max = Math.max(a,b);


      for(int i = max; i>1; i--) {

        if(a%i==0 && b%i==0) {
            return i;
        }

      }
      return 1;

    }
    public static void main(String [] args) {


    }




}
