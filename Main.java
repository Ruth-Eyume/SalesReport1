//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {


        int[][]QUARTERS={{300,150,700},{250,200,600}};

        System.out.println("PRODUCT SALES REPORT - 2025");
        System.out.println("---------------------------------------");

        ProductSales productSales=new ProductSales();



        System.out.println("Total Sales: " + productSales.TotalSales(QUARTERS));
        System.out.println("Average Sales: " + productSales.AverageSales(QUARTERS));
        System.out.println("Maximum Sales: " + productSales.MaxSales(QUARTERS));
        System.out.println("Minimum Sales: " + productSales.MinSales(QUARTERS));






}
}






