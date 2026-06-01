public class CurrencyConverter {
    private static double exchangeRate = 26000;

    public CurrencyConverter(){

    }

    public static void setRate(double rate){
        if (rate <= 0){
            System.err.println("Lỗi: thiết lập tỉ giá phải > 0. Giữ nguyên tỉ giá cũ.");
            return;
        } else {
            exchangeRate = rate;
            System.out.println("Đã cập nhật tỉ giá: 1 USD = " + rate + " VND.");
        }
    }

    public static double getRate(){
        return exchangeRate;
    }


    public static double toUSD(double vnd){
        if (vnd < 0) {
            System.out.println("Số tiền VND không thể âm. Trả về 0");
            return 0;
        }
        double usdPrice = vnd / exchangeRate;
        return usdPrice;
    }

    public static String formatUSD(double usd){
        // làm tròn 2 chữ số thập phân
        double rounded = Math.round(usd * 100.0) / 100.0;
        return String.format("%,.2f", rounded);
    }

}
