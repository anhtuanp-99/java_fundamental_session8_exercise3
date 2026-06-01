
public class Main {
    public static void main(String[] args) {


        CurrencyConverter t1 = new CurrencyConverter();

        System.out.println(CurrencyConverter.getRate());
        CurrencyConverter.setRate(28000);
        System.out.println(CurrencyConverter.getRate());

        System.out.println(CurrencyConverter.toUSD(100000));
        System.out.println(CurrencyConverter.formatUSD(3.8461538461538463));

    }
}
