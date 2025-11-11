package model;

public class Faina implements IProdus{
    int price;

    public Faina(int price){
        this.price = price;
    }

    @Override
    public int getPrice(){
        return price;
    }

    @Override
    public void displayProdus() {
        System.out.println("Faina , pret :" + price);
    }
}
