package model;

public class Sare implements IProdus{
    int price;

    public Sare(int price){
        this.price = price;
    }

    @Override
    public int getPrice(){
        return price;
    }

    @Override
    public void displayProdus() {
        System.out.println("Sare , pret :" + price);
    }
}
