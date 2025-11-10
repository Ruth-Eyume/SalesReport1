public class ProductSales implements IProduct{

    @Override
    public int TotalSales(int[][] productSales) {
        int totalSales=0;
        for (int i=0;i< productSales.length;i++){
            totalSales+=productSales[i][0]+productSales[i][1]+productSales[i][2];
        }

        return totalSales;
    }

    @Override
    public double AverageSales(int[][] productSales) {

        double total = 0;
        int count = 0;

        for (int i = 0; i < productSales.length; i++) {
            for (int j = 0; j < productSales[i].length; j++) {
                total += productSales[i][j];
                count++;
            }
        }

        return total / count;
    }


    @Override
    public int MaxSales(int[][] productSales) {

        int maxValue = Integer.MIN_VALUE;

        for (int i = 0; i < productSales.length; i++) {
            for (int j = 0; j < productSales[i].length; j++) {
                if (productSales[i][j] > maxValue) {
                    maxValue = productSales[i][j];
                }
            }
        }

        return maxValue;

    }

    @Override
    public int MinSales(int[][] productSales) {

        int minValue=Integer.MAX_VALUE;

        for (int i = 0; i < productSales.length; i++) {
            for (int j = 0; j < productSales[i].length; j++) {
                if (productSales[i][j] < minValue) {
                    minValue = productSales[i][j];
                }
            }
        }
        return minValue;
}
}

