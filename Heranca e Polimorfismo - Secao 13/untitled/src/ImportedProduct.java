public class ImportedProduct extends Product {
    private double custemsFee;

    public ImportedProduct(String name, double price, double custemsFee) {
        super(name, price);
        this.custemsFee = custemsFee;
    }

    public double getCustemsFee() {
        return custemsFee;
    }

    public void setCustemsFee(double custemsFee) {
        this.custemsFee = custemsFee;
    }

    public double totalPrice() {
        return price -= custemsFee;
    }

    @Override
    public String priceTag(){
        return "Product Name: " + Name + "\nProduct Price: " + totalPrice();
    }
}